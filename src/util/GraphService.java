package util;

import model.TurbinenGruppe;
import model.WindPark;
import res.Konstanten;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Service für Teilaufgabe 5.
 * <p>
 * Aufgaben:
 * - Graph über alle Anlagen aufbauen (Adjazenzliste).
 * - Fehlende Gesamtleistung aus der Nachbarschaft ableiten.
 */
public class GraphService {

    /**
     * Baut einen Graphen für die übergebenen Windparks.
     * Eine ungerichtete Kante wird eingetragen, wenn die Distanz <= STANDARD_REICHWEITE_KM ist.
     * <p>
     * Vorbedingung:
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Jeder Park aus parks ist als Vertex vorhanden (auch isolierte Knoten).
     * - Für jedes Paar (a,b) mit gültigen Koordinaten und Distanz <= Reichweite existiert eine Kante.
     *
     * @param parks Liste aller Parks
     * @return neuer Graph
     */
    public Graph baueGraph(List<WindPark> parks) {

        if (parks == null) {
            throw new IllegalArgumentException();
        }

        Graph graph = new Graph();

        for (WindPark wp : parks) {
            if (wp != null) {
                graph.addKnoten(wp);
            }
        }

        for (int i = Konstanten.INDEX_START; i < parks.size(); i += Konstanten.INDEX_OFFSET_NAECHSTES) {
            WindPark a = parks.get(i);
            if (a == null || a.getGeoPosition() == null) {
                continue;
            }

            for (int j = i + Konstanten.INDEX_OFFSET_NAECHSTES; j < parks.size(); j += Konstanten.INDEX_OFFSET_NAECHSTES) {
                WindPark b = parks.get(j);
                if (b == null || b.getGeoPosition() == null) {
                    continue;
                }

                float dist = Graph.berechneDistanzKm(
                        a.getGeoPosition().getBreitengrad(),
                        a.getGeoPosition().getLaengengrad(),
                        b.getGeoPosition().getBreitengrad(),
                        b.getGeoPosition().getLaengengrad());

                if (dist <= Konstanten.STANDARD_REICHWEITE_KM) {
                    graph.addEdge(a, b);
                }
            }
        }

        return graph;
    }

    /**
     * Ergänzt fehlende Gesamtleistung (MW) mit einem Nachbarschafts-Ansatz.
     * <p>
     * Strategie:
     * - Wir nehmen an, dass in einem Radius ähnliche Windverhältnisse herrschen.
     * - Für einen Park ohne gesamtleistungMW berechnen wir aus Nachbarn einen Durchschnitt
     *   "MW pro Windrad".
     * - Primär berücksichtigen wir Nachbarn, die mindestens einen Turbinen-Typ teilen
     *   (basierend auf allen TurbinenGruppen des Parks, nicht nur der ersten).
     * - Falls damit kein Durchschnitt gebildet werden kann, fallen wir auf alle Nachbarn zurück.
     * - Danach: gesamtleistungMW = avgProRad * eigeneAnzahl.
     * <p>
     * Vorbedingung:
     * - parks != null
     * - graph != null
     * <p>
     * Nachbedingung:
     * - Rückgabewert = Anzahl der Parks, deren gesamtleistungMW gesetzt wurde
     *
     * @param parks alle Parks
     * @param graph Graph (Adjazenzliste)
     * @return Anzahl ergänzter Parks
     */
    public int ergaenzeFehlendeLeistung(List<WindPark> parks, Graph graph) {

        if (parks == null) {
            throw new IllegalArgumentException();
        }
        if (graph == null) {
            throw new IllegalArgumentException();
        }

        int ergaenzt = Konstanten.MIN_ANZAHL;

        for (WindPark park : parks) {
            if (park == null) {
                continue;
            }
            if (park.getGesamtleistungMW() != null) {
                continue;
            }

            Integer anzahl = ermittleWindradAnzahl(park);
            if (anzahl == null || anzahl <= Konstanten.MIN_ANZAHL) {
                continue;
            }

            Float avgProRad = berechneAvgMwProRadMitTypFilter(park, graph);
            if (avgProRad == null) {
                avgProRad = berechneAvgMwProRadOhneTypFilter(park, graph);
            }

            if (avgProRad != null && avgProRad > Konstanten.MIN_LEISTUNG_MW) {
                park.setGesamtleistungMW(avgProRad * anzahl);
                ergaenzt += Konstanten.INDEX_OFFSET_NAECHSTES;
            }
        }

        return ergaenzt;
    }

    /**
     * Berechnet den Durchschnitt "MW pro Windrad" über alle Nachbarn eines Parks.
     * <p>
     * Vorbedingung:
     * - park != null
     * - graph != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist null, wenn kein Durchschnitt berechnet werden kann.
     * - Rückgabe > 0, wenn ein Durchschnitt berechnet werden konnte.
     *
     * @param park Bezugpark
     * @param graph Graph
     * @return Durchschnitt MW pro Windrad oder null
     */
    private Float berechneAvgMwProRadOhneTypFilter(WindPark park, Graph graph) {

        float sum = Konstanten.MIN_LEISTUNG_MW;
        int count = Konstanten.MIN_ANZAHL;

        for (WindPark n : graph.getNachbarn(park)) {
            if (n == null) {
                continue;
            }

            Float leistung = n.getGesamtleistungMW();
            Integer anzahl = ermittleWindradAnzahl(n);

            if (leistung == null || anzahl == null || anzahl <= Konstanten.MIN_ANZAHL) {
                continue;
            }

            sum += leistung / anzahl;
            count += Konstanten.INDEX_OFFSET_NAECHSTES;
        }

        return (count > Konstanten.MIN_ANZAHL) ? (sum / count) : null;
    }

    /**
     * Ermittelt die Gesamtanzahl Windräder eines Parks.
     * <p>
     * Vorbedingung:
     * - park != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist null, wenn keine Anzahl bestimmbar ist.
     * - Rückgabe > 0, wenn eine Anzahl bestimmt werden konnte.
     *
     * @param park Windpark
     * @return Anzahl oder null
     */
    private Integer ermittleWindradAnzahl(WindPark park) {

        if (park.getAnzahlGesamt() != null) {
            return park.getAnzahlGesamt();
        }

        int sum = Konstanten.MIN_ANZAHL;
        for (TurbinenGruppe g : park.getTurbinenGruppen()) {
            if (g != null && g.getAnzahl() > Konstanten.MIN_ANZAHL) {
                sum += g.getAnzahl();
            }
        }

        return (sum > Konstanten.MIN_ANZAHL) ? sum : null;
    }

    /**
     * Berechnet den Durchschnitt "MW pro Windrad" über Nachbarn,
     * aber nur über den Teil, der Typen mit dem Bezugspark teilt.
     * <p>
     * Wichtig:
     * - Wir nehmen NICHT nur die erste TurbinenGruppe.
     * - Wir sammeln alle Typen des Bezugsparks.
     * - Beim Nachbarn teilen wir Leistung durch die Anzahl der Windräder,
     *   die zu diesen Typen gehören (nicht durch die Gesamtanzahl des Nachbarparks).
     * <p>
     * Vorbedingung:
     * - park != null
     * - graph != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist null, wenn kein Durchschnitt berechnet werden kann.
     * - Rückgabe > 0, wenn ein Durchschnitt berechnet werden konnte.
     *
     * @param park Bezugpark
     * @param graph Graph
     * @return Durchschnitt MW pro Windrad (typbasiert) oder null
     */
    private Float berechneAvgMwProRadMitTypFilter(WindPark park, Graph graph) {

        if (park == null) {
            throw new IllegalArgumentException();
        }
        if (graph == null) {
            throw new IllegalArgumentException();
        }

        Set<String> typenDesParks = ermittleTypMenge(park);
        if (typenDesParks.isEmpty()) {
            return null;
        }

        float sum = Konstanten.MIN_LEISTUNG_MW;
        int count = Konstanten.MIN_ANZAHL;

        for (WindPark n : graph.getNachbarn(park)) {
            if (n == null) {
                continue;
            }

            Float leistung = n.getGesamtleistungMW();
            if (leistung == null) {
                continue;
            }

            int anzahlPassend = ermittleAnzahlPassenderTypen(n, typenDesParks);
            if (anzahlPassend <= Konstanten.MIN_ANZAHL) {
                continue;
            }

            sum += leistung / anzahlPassend;
            count += Konstanten.INDEX_OFFSET_NAECHSTES;
        }

        return (count > Konstanten.MIN_ANZAHL) ? (sum / count) : null;
    }

    /**
     * Ermittelt alle normalisierten Typ-Bezeichnungen eines Parks (aus allen TurbinenGruppen).
     * <p>
     * Vorbedingung:
     * - park != null
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     *
     * @param park Park
     * @return Menge der Typen (kann leer sein)
     */
    private Set<String> ermittleTypMenge(WindPark park) {

        if (park == null) {
            throw new IllegalArgumentException();
        }

        Set<String> typen = new HashSet<String>();

        for (TurbinenGruppe g : park.getTurbinenGruppen()) {
            if (g == null) {
                continue;
            }

            String typ = normalisiereTypFilter(g.getTypBezeichnung());
            if (typ.isEmpty()) {
                continue;
            }

            typen.add(typ);
        }

        return typen;
    }

    /**
     * Ermittelt die Anzahl Windräder eines Parks, deren Typ in einer gegebenen Typ-Menge liegt.
     * <p>
     * Vorbedingung:
     * - park != null
     * - typen != null
     * <p>
     * Nachbedingung:
     * - Rückgabe >= 0
     *
     * @param park Park
     * @param typen Menge normalisierter Typen
     * @return Summe der Anzahlen passender TurbinenGruppen
     */
    private int ermittleAnzahlPassenderTypen(WindPark park, Set<String> typen) {

        if (park == null) {
            throw new IllegalArgumentException();
        }
        if (typen == null) {
            throw new IllegalArgumentException();
        }

        int sum = Konstanten.MIN_ANZAHL;

        for (TurbinenGruppe g : park.getTurbinenGruppen()) {
            if (g == null) {
                continue;
            }
            if (g.getAnzahl() <= Konstanten.MIN_ANZAHL) {
                continue;
            }

            String typ = normalisiereTypFilter(g.getTypBezeichnung());
            if (typ.isEmpty()) {
                continue;
            }

            if (typen.contains(typ)) {
                sum += g.getAnzahl();
            }
        }

        return sum;
    }

    /**
     * Normalisiert den Typ-Filter (Trim + Lowercase + Whitespace reduzieren).
     * <p>
     * Vorbedingung: keine (s darf null sein)
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     *
     * @param s Filtertext
     * @return normalisierter Filtertext
     */
    private String normalisiereTypFilter(String s) {
        if (s == null) {
            return "";
        }

        String t = s.trim().toLowerCase(Locale.ROOT);
        return t.replaceAll(Konstanten.REGEX_WHITESPACE, String.valueOf(Konstanten.ZEICHEN_SPACE));
    }
}
