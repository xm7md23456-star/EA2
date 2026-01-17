package util;

import model.TagesPlan;
import model.TurbinenGruppe;
import model.WartungsAktion;
import model.WartungsPlan;
import model.WindPark;
import res.Konstanten;
import res.TextKonstanten;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Service zur Wartungsplanung (Teilaufgabe 6).
 * <p>
 * Anforderungen (Aufgabenstellung + Nutzer-Hinweis):
 * - Pro Hersteller ein eigenes Wegenetz (Graph) verwenden.
 * - Pro Windrad werden WARTUNG_STUNDEN_PRO_WINDRAD Stunden Wartung angesetzt.
 * - Team arbeitet von ARBEITSBEGINN_UHR bis ARBEITSENDE_UHR (Wartung).
 * - Fahrt ist NUR im Zeitfenster FAHRT_BEGINN_UHR bis FAHRT_ENDE_UHR erlaubt (16–18).
 * - Wenn der nächste Park nicht bis 18:00 erreichbar ist: Zwischenstopp, Restfahrt am nächsten Tag fortsetzen.
 * - Geschwindigkeits-Sonderregel:
 *   Wenn die Startdistanz einer neuen Fahrt > 120 km ist, gilt für die gesamte Fahrt konstant 120 km/h
 *   (auch wenn die Restdistanz später unter 120 km fällt).
 * <p>
 */
public class WartungsplanungService {

    /**
     * Plant die Wartung für alle Parks eines Herstellers.
     * <p>
     * Vorbedingung:
     * - hersteller != null
     * - startPark != null
     * - herstellerParks != null
     * - graph != null
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     * - Wartung findet nur zwischen ARBEITSBEGINN_UHR und ARBEITSENDE_UHR statt
     * - Fahrt findet nur zwischen FAHRT_BEGINN_UHR und FAHRT_ENDE_UHR statt
     * - Unvollständige Fahrten werden über Tage fortgesetzt (Zwischenstopp)
     *
     * @param hersteller Herstellername
     * @param startPark Startpark
     * @param herstellerParks Parks des Herstellers
     * @param graph Wegenetz (Graph)
     * @return WartungsPlan
     */
    public WartungsPlan planeWartung(String hersteller, WindPark startPark, List<WindPark> herstellerParks, Graph graph) {

        Map<WindPark, Integer> offeneRaeder = initialisiereOffeneRaeder(herstellerParks, hersteller);
        WartungsPlan plan = new WartungsPlan(hersteller, startPark.getName());

        WindPark aktuellerPark = startPark;
        int tagNr = Konstanten.MIN_TAG_NR;

        WindPark zielPark = null;
        float restKm = Konstanten.MIN_STUNDEN;
        float geschwindigkeitKmh = Konstanten.MIN_STUNDEN;

        while (existiertNochWartung(offeneRaeder) || istUnterwegs(zielPark, restKm)) {

            TagesPlan tag = new TagesPlan(tagNr);

            // =========================================================
            // Phase 1: 08:00–16:00 (NUR Wartung oder Warten / Zwischenhalt)
            // =========================================================
            if (istUnterwegs(zielPark, restKm)) {

                tag.fuegeAktionHinzu(new WartungsAktion(
                        Konstanten.ARBEITSBEGINN_UHR,
                        Konstanten.ARBEITSENDE_UHR,
                        TextKonstanten.TXT_ZWISCHENHALT
                ));

            } else {

                float zeit = Konstanten.ARBEITSBEGINN_UHR;

                Integer raederOffen = offeneRaeder.get(aktuellerPark);
                if (raederOffen != null && raederOffen > Konstanten.MIN_ANZAHL) {

                    float maxWartungHeute = Konstanten.ARBEITSENDE_UHR - zeit;
                    int maxRaederHeute = (int) (maxWartungHeute / Konstanten.WARTUNG_STUNDEN_PRO_WINDRAD);

                    int zuWarten = Math.min(raederOffen, maxRaederHeute);
                    if (zuWarten > Konstanten.MIN_ANZAHL) {

                        float dauer = zuWarten * Konstanten.WARTUNG_STUNDEN_PRO_WINDRAD;

                        tag.fuegeAktionHinzu(new WartungsAktion(
                                zeit,
                                zeit + dauer,
                                TextKonstanten.TXT_WARTUNG
                                        + TextKonstanten.TXT_SPACE + aktuellerPark.getName()
                                        + TextKonstanten.TXT_SPACE + TextKonstanten.TXT_KLAMMER_AUF
                                        + zuWarten + TextKonstanten.TXT_SPACE + TextKonstanten.TXT_WINDRAEDER
                                        + TextKonstanten.TXT_KLAMMER_ZU
                        ));

                        plan.addWartung(dauer);
                        offeneRaeder.put(aktuellerPark, raederOffen - zuWarten);
                        zeit = zeit + dauer;
                    }
                }

                if (zeit < Konstanten.ARBEITSENDE_UHR) {
                    tag.fuegeAktionHinzu(new WartungsAktion(
                            zeit,
                            Konstanten.ARBEITSENDE_UHR,
                            TextKonstanten.TXT_WARTEN
                    ));
                }
            }

            // =========================================================
            // Phase 2: 16:00–18:00 (NUR Fahrten, mit Zwischenstopp)
            // =========================================================
            float zeitFahrt = Konstanten.FAHRT_BEGINN_UHR;

            while (zeitFahrt < Konstanten.FAHRT_ENDE_UHR && (existiertNochWartung(offeneRaeder) || istUnterwegs(zielPark, restKm))) {

                if (!istUnterwegs(zielPark, restKm)) {

                    Integer restAmOrt = offeneRaeder.get(aktuellerPark);
                    if (restAmOrt != null && restAmOrt > Konstanten.MIN_ANZAHL) {
                        break;
                    }

                    WindPark naechster = waehleNaechstenPark(aktuellerPark, offeneRaeder, graph);
                    if (naechster == null) {
                        break;
                    }

                    Float distKm = dijkstraDistanzKm(aktuellerPark, naechster, graph);
                    if (distKm == null) {
                        distKm = direktDistanzKm(aktuellerPark, naechster);
                    }
                    if (distKm == null || distKm <= Konstanten.MIN_STUNDEN) {
                        break;
                    }

                    zielPark = naechster;
                    restKm = distKm;

                    // Speed wird EINMAL pro Fahrt gesetzt und dann nicht mehr geändert.
                    geschwindigkeitKmh = bestimmeKonstanteGeschwindigkeitKmh(restKm);
                }

                float verbleibendeZeit = Konstanten.FAHRT_ENDE_UHR - zeitFahrt;
                float moeglicheKm = verbleibendeZeit * geschwindigkeitKmh;

                if (restKm <= moeglicheKm) {

                    float benoetigteZeit = restKm / geschwindigkeitKmh;

                    tag.fuegeAktionHinzu(new WartungsAktion(
                            zeitFahrt,
                            zeitFahrt + benoetigteZeit,
                            TextKonstanten.TXT_FAHRT
                                    + TextKonstanten.TXT_SPACE + aktuellerPark.getName()
                                    + TextKonstanten.TXT_ARROW_RIGHT + zielPark.getName()
                    ));

                    plan.addFahrt(benoetigteZeit);
                    zeitFahrt = zeitFahrt + benoetigteZeit;

                    aktuellerPark = zielPark;

                    zielPark = null;
                    restKm = Konstanten.MIN_STUNDEN;
                    geschwindigkeitKmh = Konstanten.MIN_STUNDEN;

                } else {

                    tag.fuegeAktionHinzu(new WartungsAktion(
                            zeitFahrt,
                            Konstanten.FAHRT_ENDE_UHR,
                            TextKonstanten.TXT_FAHRT
                                    + TextKonstanten.TXT_SPACE + aktuellerPark.getName()
                                    + TextKonstanten.TXT_ARROW_RIGHT + zielPark.getName()
                    ));

                    plan.addFahrt(verbleibendeZeit);
                    restKm = restKm - moeglicheKm;
                    zeitFahrt = Konstanten.FAHRT_ENDE_UHR;
                }

                if (zeitFahrt < Konstanten.FAHRT_ENDE_UHR && !istUnterwegs(zielPark, restKm)) {
                    Integer restNachAnkunft = offeneRaeder.get(aktuellerPark);
                    if (restNachAnkunft != null && restNachAnkunft > Konstanten.MIN_ANZAHL) {
                        break;
                    }
                }
            }

            // Sicherheitsnetz: Tag ohne Aktionen bedeutet "festgefahren".
            if (tag.getAktionen().isEmpty()) {
                throw new IllegalStateException(
                        TextKonstanten.TXT_EXCEPTION_PLANUNG_PREFIX
                                + tagNr
                                + TextKonstanten.TXT_EXCEPTION_PLANUNG_SUFFIX
                                + TextKonstanten.TXT_PUNKT
                );
            }

            plan.fuegeTagHinzu(tag);
            tagNr = tagNr + Konstanten.INDEX_OFFSET_NAECHSTES;
        }

        return plan;
    }

    /**
     * Prüft, ob aktuell eine Fahrt fortgesetzt werden muss.
     * <p>
     * Vorbedingung: keine
     * <p>
     * Nachbedingung:
     * - true genau dann, wenn zielPark != null und restKm > 0
     *
     * @param zielPark Zielpark
     * @param restKm Restdistanz
     * @return true, wenn Team unterwegs ist
     */
    private boolean istUnterwegs(WindPark zielPark, float restKm) {
        return zielPark != null && restKm > Konstanten.MIN_STUNDEN;
    }

    /**
     * Bestimmt die konstante Geschwindigkeit für eine gesamte Fahrt.
     * <p>
     * Vorbedingung:
     * - startDistKm >= 0
     * <p>
     * Nachbedingung:
     * - Rückgabe > 0
     * - Wenn startDistKm > 120, dann Rückgabe == 120
     *
     * @param startDistKm Startdistanz der Fahrt
     * @return konstante Geschwindigkeit (km/h)
     */
    private float bestimmeKonstanteGeschwindigkeitKmh(float startDistKm) {
        if (startDistKm > Konstanten.DISTANZ_SCHNELL_KM) {
            return Konstanten.FAHRTGESCHWINDIGKEIT_SCHNELL_KMH;
        }
        return Konstanten.FAHRTGESCHWINDIGKEIT_KMH;
    }

    /**
     * Initialisiert offene Windräder pro Park (nur gewählter Hersteller).
     * <p>
     * Vorbedingung:
     * - parks != null
     * - hersteller != null
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     * - Enthält nur Parks mit Anzahl > 0
     */
    private Map<WindPark, Integer> initialisiereOffeneRaeder(List<WindPark> parks, String hersteller) {

        Map<WindPark, Integer> map = new HashMap<>();

        for (WindPark p : parks) {
            if (p == null) {
                continue;
            }

            Integer anzahl = ermittleWindradAnzahlFuerHersteller(p, hersteller);
            if (anzahl != null && anzahl > Konstanten.MIN_ANZAHL) {
                map.put(p, anzahl);
            }
        }

        return map;
    }

    /**
     * Prüft, ob noch Wartung offen ist.
     * <p>
     * Vorbedingung:
     * - offeneRaeder != null
     * <p>
     * Nachbedingung:
     * - true genau dann, wenn irgendein Wert > 0 ist
     */
    private boolean existiertNochWartung(Map<WindPark, Integer> offeneRaeder) {

        for (Integer v : offeneRaeder.values()) {
            if (v != null && v > Konstanten.MIN_ANZAHL) {
                return true;
            }
        }

        return false;
    }

    /**
     * Ermittelt die Anzahl zu wartender Windräder im Park NUR für den gewählten Hersteller.
     * <p>
     * Vorbedingung:
     * - park != null
     * - hersteller != null
     * <p>
     * Nachbedingung:
     * - Rückgabe == null oder Rückgabe > 0
     */
    private Integer ermittleWindradAnzahlFuerHersteller(WindPark park, String hersteller) {

        String needle = normalisiereHerstellerText(hersteller);
        if (needle.isEmpty()) {
            return null;
        }

        int sum = Konstanten.MIN_ANZAHL;

        for (TurbinenGruppe g : park.getTurbinenGruppen()) {
            if (g == null) {
                continue;
            }

            String token = extrahiereHerstellerToken(g.getTypBezeichnung());
            if (token == null) {
                continue;
            }

            String tokenNorm = normalisiereHerstellerText(token);
            if (tokenNorm.equals(needle)) {
                if (g.getAnzahl() > Konstanten.MIN_ANZAHL) {
                    sum = sum + g.getAnzahl();
                }
            }
        }

        if (sum > Konstanten.MIN_ANZAHL) {
            return sum;
        }

        return null;
    }

    /**
     * Normalisiert Herstellertext (Trim, Lowercase, NBSP->Space, Whitespace reduzieren).
     * <p>
     * Vorbedingung: keine
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     */
    private String normalisiereHerstellerText(String s) {
        if (s == null) {
            return TextKonstanten.TXT_LEER;
        }

        String t = s.replace(Konstanten.ZEICHEN_NBSP, Konstanten.ZEICHEN_SPACE)
                .trim()
                .toLowerCase(Locale.ROOT);

        return t.replaceAll(Konstanten.REGEX_WHITESPACE, String.valueOf(Konstanten.ZEICHEN_SPACE));
    }

    /**
     * Extrahiert den Hersteller-Token (erstes Wort) aus einer Typbezeichnung.
     * <p>
     * Vorbedingung: keine
     * <p>
     * Nachbedingung:
     * - Rückgabe == null oder Rückgabe ist nicht leer
     */
    private String extrahiereHerstellerToken(String typ) {
        if (typ == null) {
            return null;
        }

        String t = typ.replace(Konstanten.ZEICHEN_NBSP, Konstanten.ZEICHEN_SPACE).trim();
        if (t.isEmpty()) {
            return null;
        }

        int idx = t.indexOf(Konstanten.ZEICHEN_SPACE);
        if (idx == Konstanten.INDEX_NICHT_GEFUNDEN) {
            return t;
        }

        String token = t.substring(Konstanten.INDEX_START, idx).trim();
        return token.isEmpty() ? null : token;
    }

    /**
     * Direkte Distanz (km) zwischen zwei Parks (GeoPosition nötig).
     * <p>
     * Vorbedingung:
     * - a != null
     * - b != null
     * <p>
     * Nachbedingung:
     * - Rückgabe == null oder Rückgabe >= 0
     */
    private Float direktDistanzKm(WindPark a, WindPark b) {

        if (a.getGeoPosition() == null || b.getGeoPosition() == null) {
            return null;
        }

        return Graph.berechneDistanzKm(
                a.getGeoPosition().getBreitengrad(), a.getGeoPosition().getLaengengrad(),
                b.getGeoPosition().getBreitengrad(), b.getGeoPosition().getLaengengrad()
        );
    }

    /**
     * Wählt aus einer Distanz-Map den nächsten unbesuchten Park (kleinste Distanz).
     * <p>
     * Vorbedingung:
     * - dist != null
     * - besucht != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist ein Park aus dist, der nicht in besucht ist, oder null
     */
    private WindPark waehleNaechstenUnbesuchten(Map<WindPark, Float> dist, Set<WindPark> besucht) {

        WindPark bester = null;
        float best = Float.POSITIVE_INFINITY;

        for (Map.Entry<WindPark, Float> e : dist.entrySet()) {

            WindPark k = e.getKey();
            Float d = e.getValue();

            if (k == null || besucht.contains(k)) {
                continue;
            }

            if (d != null && d < best) {
                best = d;
                bester = k;
            }
        }

        return bester;
    }

    /**
     * Dijkstra: Kürzeste Distanz (km) von start nach ziel im Graphen.
     * <p>
     * Vorbedingung:
     * - start != null
     * - ziel != null
     * - graph != null
     * <p>
     * Nachbedingung:
     * - Rückgabe == null, wenn ziel nicht erreichbar ist
     * - sonst Rückgabe >= 0
     */
    private Float dijkstraDistanzKm(WindPark start, WindPark ziel, Graph graph) {

        if (start.getGeoPosition() == null || ziel.getGeoPosition() == null) {
            return null;
        }

        Set<WindPark> besucht = new HashSet<>();
        Map<WindPark, Float> dist = new HashMap<>();

        dist.put(start, Konstanten.MIN_STUNDEN);

        while (true) {

            WindPark aktueller = waehleNaechstenUnbesuchten(dist, besucht);
            if (aktueller == null) {
                return null;
            }

            if (aktueller.equals(ziel)) {
                return dist.get(aktueller);
            }

            besucht.add(aktueller);

            for (WindPark n : graph.getNachbarn(aktueller)) {

                if (n == null || besucht.contains(n)) {
                    continue;
                }
                if (aktueller.getGeoPosition() == null || n.getGeoPosition() == null) {
                    continue;
                }

                float kantenDist = Graph.berechneDistanzKm(
                        aktueller.getGeoPosition().getBreitengrad(),
                        aktueller.getGeoPosition().getLaengengrad(),
                        n.getGeoPosition().getBreitengrad(),
                        n.getGeoPosition().getLaengengrad()
                );

                Float distAkt = dist.get(aktueller);
                if (distAkt == null) {
                    continue;
                }

                float neu = distAkt + kantenDist;
                Float alt = dist.get(n);

                if (alt == null || neu < alt) {
                    dist.put(n, neu);
                }
            }
        }
    }

    /**
     * Wählt den nächsten Park, der noch offene Räder hat (minimale Fahrzeit über kürzeste Distanz).
     * <p>
     * Vorbedingung:
     * - aktuell != null
     * - offeneRaeder != null
     * - graph != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist ein Park aus offeneRaeder mit Wert > 0 und != aktuell, oder null
     */
    private WindPark waehleNaechstenPark(WindPark aktuell, Map<WindPark, Integer> offeneRaeder, Graph graph) {

        WindPark bester = null;
        float besteZeit = Float.POSITIVE_INFINITY;

        Map<WindPark, Float> distKmVonAktuell = null;
        if (aktuell.getGeoPosition() != null) {
            distKmVonAktuell = dijkstraAlleDistanzenKm(aktuell, graph);
        }

        for (Map.Entry<WindPark, Integer> e : offeneRaeder.entrySet()) {

            WindPark kandidat = e.getKey();
            Integer offen = e.getValue();

            if (kandidat == null) {
                continue;
            }
            if (offen == null || offen <= Konstanten.MIN_ANZAHL) {
                continue;
            }
            if (kandidat.equals(aktuell)) {
                continue;
            }
            if (kandidat.getGeoPosition() == null) {
                continue;
            }

            Float distKm = null;
            if (distKmVonAktuell != null) {
                distKm = distKmVonAktuell.get(kandidat);
            }
            if (distKm == null) {
                distKm = direktDistanzKm(aktuell, kandidat);
            }
            if (distKm == null || distKm <= Konstanten.MIN_STUNDEN) {
                continue;
            }

            float t = distKm / Konstanten.FAHRTGESCHWINDIGKEIT_KMH;
            if (t > Konstanten.MIN_STUNDEN && t < besteZeit) {
                besteZeit = t;
                bester = kandidat;
            }
        }

        return bester;
    }

    /**
     * Dijkstra: kürzeste Distanzen (km) vom Startknoten zu allen erreichbaren Knoten.
     * <p>
     * Vorbedingung:
     * - start != null
     * - graph != null
     * - start besitzt GeoPosition
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     * - Rückgabe enthält start mit Distanz 0
     */
    private Map<WindPark, Float> dijkstraAlleDistanzenKm(WindPark start, Graph graph) {

        Map<WindPark, Float> dist = new HashMap<>();
        Set<WindPark> besucht = new HashSet<>();

        dist.put(start, Konstanten.MIN_STUNDEN);

        while (true) {

            WindPark aktueller = waehleNaechstenUnbesuchten(dist, besucht);
            if (aktueller == null) {
                break;
            }

            besucht.add(aktueller);

            for (WindPark n : graph.getNachbarn(aktueller)) {

                if (n == null || besucht.contains(n)) {
                    continue;
                }
                if (aktueller.getGeoPosition() == null || n.getGeoPosition() == null) {
                    continue;
                }

                float kantenDist = Graph.berechneDistanzKm(
                        aktueller.getGeoPosition().getBreitengrad(),
                        aktueller.getGeoPosition().getLaengengrad(),
                        n.getGeoPosition().getBreitengrad(),
                        n.getGeoPosition().getLaengengrad()
                );

                Float distAktuell = dist.get(aktueller);
                if (distAktuell == null) {
                    continue;
                }

                float neu = distAktuell + kantenDist;
                Float alt = dist.get(n);

                if (alt == null || neu < alt) {
                    dist.put(n, neu);
                }
            }
        }

        return dist;
    }
}
