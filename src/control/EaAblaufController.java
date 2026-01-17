package control;

import model.TagesPlan;
import model.WartungsAktion;
import model.WartungsPlan;
import model.WindPark;
import res.Konstanten;
import res.TextKonstanten;
import util.Analyse;
import util.DoppelteWindpark;
import util.GeoKorrekturService;
import util.Graph;
import util.GraphService;
import util.HerstellerService;
import util.Sortierung;
import util.StopUhr;
import util.WartungsplanungService;
import util.ZeitFormat;
import view.KonsoleView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

/**
 * Ablaufcontroller der EA.
 * <p>
 * Aufgabe:
 * - Steuert die Reihenfolge der Teilaufgaben 1–6.
 * - Ruft Services auf.
 * - Nutzt Views für Ein- und Ausgabe.
 * <p>
 * WICHTIG:
 * - Hier steckt Steuerlogik, aber KEINE komplizierten Berechnungsdetails.
 * - Berechnungen gehören in Services.
 *
 * Vorbedingung: -
 * Nachbedingung: -
 */
public class EaAblaufController implements TextKonstanten {

    private final KonsoleView out;
    private final WindparkController windparkController;
    private final GraphService graphService;

    /**
     * Erstellt den Ablaufcontroller.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Controller ist initialisiert und startbereit.
     */
    public EaAblaufController() {
        this.out = new KonsoleView();
        this.windparkController = new WindparkController();
        this.graphService = new GraphService();
    }

    /**
     * Startet den kompletten Ablauf.
     * <p>
     * Vorbedingung:
     * - Keine.
     * <p>
     * Nachbedingung:
     * - Teilaufgaben 1–6 wurden in sinnvoller Reihenfolge ausgeführt.
     */
    public void starteProgramm() {
        out.druckeTitel(TXT_TITEL);

        StopUhr uhr = new StopUhr();

        List<WindPark> parks = fuehreTeilaufgabe1CsvLaden(uhr);
        if (parks == null) {
            out.druckeZeile(TXT_ENDE);
            return;
        }

        parks = fuehreTeilaufgabe2KorrekturUndRedundanz(parks, uhr);

        fuehreTeilaufgabe3Sortieren(parks, uhr);
        fuehreTeilaufgabe4Analyse(parks, uhr);

        // HIER: fehlende Leistung VORHER zählen
        int fehlendVorher = 0;
        for (WindPark p : parks) {
            if (p != null && p.getGesamtleistungMW() == null) {
                fehlendVorher++;
            }
        }

        fuehreTeilaufgabe5GraphUndLeistung(parks);

        int fehlendNachher = 0;
        for (WindPark p : parks) {
            if (p != null && p.getGesamtleistungMW() == null) {
                fehlendNachher++;
            }
        }

        System.out.println("Fehlend vorher: " + fehlendVorher);
        System.out.println("Fehlend nachher: " + fehlendNachher);

        fuehreTeilaufgabe6Wartungsplanung(parks);

        out.druckeZeile(TXT_ENDE);
    }

    /**
     * Teilaufgabe 1: CSV laden.
     * <p>
     * Vorbedingung:
     * - uhr != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist eine Liste oder null (bei IO-Fehler).
     * - Zeitmessung und Anzahl der Datensätze wurden ausgegeben.
     *
     * @param uhr Stoppuhr
     * @return Liste der Windparks oder null bei Fehler
     */
    private List<WindPark> fuehreTeilaufgabe1CsvLaden(StopUhr uhr) {

        out.druckeAbschnitt(TXT_T1);

        List<WindPark> parks;
        try {
            parks = windparkController.ladeWindparks();
        } catch (IOException e) {
            out.druckeZeile(TXT_FEHLER_CSV_PREFIX + e.getMessage());
            return null;
        }

        out.druckeZeit(TXT_ZEIT_CSV_LADEN, uhr.messeUndStarteNeu());
        out.druckeZeile(TXT_LABEL_ANZAHL_EINGELESEN + parks.size());

        return parks;
    }

    /**
     * Teilaufgabe 2: Koordinaten prüfen/korrigieren und Duplikate entfernen.
     * <p>
     * Vorbedingung:
     * - parks != null
     * - uhr != null
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     * - Koordinaten wurden ggf. korrigiert.
     * - Redundante Parks wurden entfernt.
     *
     * @param parks Eingabeliste
     * @param uhr Stoppuhr
     * @return bereinigte Liste
     */
    private List<WindPark> fuehreTeilaufgabe2KorrekturUndRedundanz(List<WindPark> parks, StopUhr uhr) {

        out.druckeAbschnitt(TXT_T2);

        List<String> meldungen = GeoKorrekturService.korrigiereKoordinaten(parks);
        out.druckeMeldungen(meldungen);
        out.druckeAnzahlKoordinaten(meldungen.size());

        List<WindPark> bereinigt = DoppelteWindpark.entferneRedundanteWindpark(parks);

        out.druckeZeile(TXT_LABEL_ANZAHL_NACH_REDUNDANZ + bereinigt.size());
        out.druckeZeit(TXT_ZEIT_KOORD_REDUNDANZ, uhr.messeUndStarteNeu());

        return bereinigt;
    }

    /**
     * Teilaufgabe 3: Sortieren nach verschiedenen Kriterien und Beispielausgabe.
     * <p>
     * Vorbedingung:
     * - parks != null
     * - uhr != null
     * <p>
     * Nachbedingung:
     * - Sortierungen wurden durchgeführt.
     * - Beispielausgaben wurden geschrieben.
     *
     * @param parks Eingabeliste
     * @param uhr Stoppuhr
     */
    private void fuehreTeilaufgabe3Sortieren(List<WindPark> parks, StopUhr uhr) {

        out.druckeAbschnitt(TXT_T3);

        List<WindPark> nachAnzahl = Sortierung.sortiereNachAnzahlDannName(parks);
        out.druckeZeit(TXT_ZEIT_SORT_WINDRAEDER_NAME, uhr.messeUndStarteNeu());
        out.druckeZeile(BEISPIELE_WINDRAEDER_NAME);
        out.druckeBeispiele(nachAnzahl, Konstanten.BEISPIEL_ANZAHL);

        List<WindPark> nachLeistung = Sortierung.sortiereNachLeistung(parks);
        out.druckeZeit(TXT_ZEIT_SORT_LEISTUNG, uhr.messeUndStarteNeu());
        out.druckeZeile(TXT_TOP_BEISPIELE_LEISTUNG);
        out.druckeBeispiele(nachLeistung, Konstanten.BEISPIEL_ANZAHL);
    }

    /**
     * Teilaufgabe 4: Analyse.
     * <p>
     * Vorbedingung:
     * - parks != null
     * - uhr != null
     * <p>
     * Nachbedingung:
     * - Analyseergebnisse wurden berechnet und ausgegeben.
     *
     * @param parks Eingabeliste
     * @param uhr Stoppuhr
     */
    private void fuehreTeilaufgabe4Analyse(List<WindPark> parks, StopUhr uhr) {


        out.druckeAbschnitt(TXT_T4);

        WindPark suedlich = Analyse.findeSuedlichstenPark(parks);
        WindPark staerkster = Analyse.findeHoechsteLeistung(parks);
        WindPark meisten = Analyse.findeMeistenRaeder(parks);
        float summe = Analyse.summeAllerLeistungen(parks);

        out.druckeZeit(TXT_ZEIT_ANALYSE, uhr.messeUndStarteNeu());

        out.druckeZeile(TXT_LABEL_SUEDLICHSTER + kurzInfoOderNichtBestimmbar(suedlich));
        out.druckeZeile(TXT_LABEL_HOECHSTE_LEISTUNG + kurzInfoOderNichtBestimmbar(staerkster));
        out.druckeZeile(TXT_LABEL_MEISTE_RAEDER + kurzInfoOderNichtBestimmbar(meisten));
        out.druckeZeile(TXT_LABEL_SUMME_LEISTUNG + String.format(FMT_MW_ZWEI_NACHKOMMA, summe));
    }

    /**
     * Liefert eine Kurzinfo oder den Text "nicht bestimmbar".
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     *
     * @param park Windpark oder null
     * @return Kurzinfo oder Fallback
     */
    private String kurzInfoOderNichtBestimmbar(WindPark park) {
        if (park == null) {
            return TXT_NICHT_BESTIMMBAR;
        }

        String info = park.getKurzInfo();
        return (info == null) ? TXT_NICHT_BESTIMMBAR : info;
    }

    /**
     * Teilaufgabe 5: Graph bauen und fehlende Leistung ableiten.
     * <p>
     * Vorbedingung:
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Graph wurde gebaut und (als String) ausgegeben.
     * - Fehlende Leistungen wurden (wo möglich) ergänzt.
     *
     * @param parks Eingabeliste
     */
    private void fuehreTeilaufgabe5GraphUndLeistung(List<WindPark> parks) {

        out.druckeAbschnitt(TXT_T5);

        StopUhr uhrGraph = new StopUhr();
        Graph graph = graphService.baueGraph(parks);
        long msGraph = uhrGraph.messeUndStarteNeu();

        out.druckeZeile(graph.toString());

        out.druckeZeile(TXT_GRAPH_KONSTRUIERE + Konstanten.STANDARD_REICHWEITE_KM + TXT_KM);
        out.druckeZeile(TXT_GRAPH_IN + msGraph + TXT_MS + TXT_GRAPH_KONSTRUIERT);
        out.druckeZeile(TXT_ANZAHL_ANLAGEN + graph.getAdjazenzListe().size());

        StopUhr uhrLeistung = new StopUhr();
        int ergaenzt = graphService.ergaenzeFehlendeLeistung(parks, graph);
        long msLeistung = uhrLeistung.messeUndStarteNeu();

        out.druckeZeile(TXT_ERGAENZTE_LEISTUNG + ergaenzt);
        out.druckeZeile(TXT_GRAPH_IN + msLeistung + TXT_MS + TXT_SPACE + TXT_LEISTUNG_ERGAENZT);
    }

    /**
     * Teilaufgabe 6: Wartungsplanung (interaktiv).
     * <p>
     * Vorbedingung:
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Falls Eingaben gültig waren, wurde ein Wartungsplan ausgegeben.
     *
     * @param parks Eingabeliste
     */
    private void fuehreTeilaufgabe6Wartungsplanung(List<WindPark> parks) {


        out.druckeAbschnitt(TXT_T6);

        try (Scanner sc = new Scanner(System.in)) {
            String hersteller = frageHersteller(sc, parks);
            if (hersteller == null) {
                out.druckeZeile(TXT_HERSTELLER_NICHT_GEFUNDEN);
                return;
            }

            List<WindPark> herstellerParks = filtereNachHersteller(parks, hersteller);

            WindPark startPark = frageStartPark(sc, herstellerParks);
            if (startPark == null) {
                out.druckeZeile(TXT_NICHT_GEFUNDEN);
                return;
            }

            Graph graphHersteller = graphService.baueGraph(herstellerParks);

            StopUhr uhrPlan = new StopUhr();
            WartungsPlan plan = new WartungsplanungService().planeWartung(hersteller, startPark, herstellerParks, graphHersteller);
            long msPlan = uhrPlan.messeUndStarteNeu();

            out.druckeZeile(TXT_GRAPH_IN + msPlan + TXT_MS + TXT_SPACE + TXT_WARTUNGSPLAN_ERSTELLT);
            druckeWartungsPlan(plan);

        } catch (IllegalStateException e) {
            out.druckeZeile(e.getMessage());
        }
    }

    /**
     * Fragt den Hersteller EXAKT ab (Groß-/Kleinschreibung egal).
     * <p>
     * Vorbedingung:
     * - sc != null
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist ein Herstellername aus den Daten oder null.
     * - Es gibt höchstens einen Treffer, da exakt verglichen wird.
     *
     * @param sc Scanner
     * @param parks Parks
     * @return Hersteller oder null
     */
    private String frageHersteller(Scanner sc, List<WindPark> parks) {
        out.druckeZeile(TXT_FRAGE_HERSTELLER);

        String eingabe = sc.nextLine();
        if (eingabe == null) {
            return null;
        }

        String needle = eingabe.trim();
        if (needle.isBlank()) {
            return null;
        }

        Set<String> herstellerSet = new HashSet<>();
        for (WindPark p : parks) {
            if (p == null) {
                continue;
            }

            String h = HerstellerService.bestimmeHersteller(p);
            if (h != null && !h.trim().isBlank()) {
                herstellerSet.add(h.trim());
            }
        }

        for (String h : herstellerSet) {
            if (h == null) {
                continue;
            }

            if (h.equalsIgnoreCase(needle)) {
                return h;
            }
        }

        return null;
    }


    /**
     * Fragt den Startpark per Teilstring ab.
     * <p>
     * Vorbedingung:
     * - sc != null
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist der erste passende Park oder null.
     *
     * @param sc Scanner
     * @param parks Parks (bereits auf Hersteller gefiltert)
     * @return Startpark oder null
     */
    private WindPark frageStartPark(Scanner sc, List<WindPark> parks) {

        out.druckeZeile(TXT_FRAGE_STARTPARK);

        String eingabe = sc.nextLine();
        if (eingabe == null) {
            return null;
        }

        String needle = eingabe.trim().toLowerCase(Locale.ROOT);
        if (needle.isBlank()) {
            return null;
        }

        for (WindPark p : parks) {
            if (p == null || p.getName() == null) {
                continue;
            }

            if (p.getName().toLowerCase(Locale.ROOT).contains(needle)) {
                return p;
            }
        }

        return null;
    }

    /**
     * Filtert Parks nach Hersteller.
     * <p>
     * Vorbedingung:
     * - parks != null
     * - hersteller != null
     * <p>
     * Nachbedingung:
     * - Rückgabe enthält alle Parks, deren Hersteller exakt übereinstimmt.
     *
     * @param parks Parks
     * @param hersteller Hersteller
     * @return gefilterte Liste
     */
    private List<WindPark> filtereNachHersteller(List<WindPark> parks, String hersteller) {


        List<WindPark> res = new ArrayList<>();
        for (WindPark p : parks) {
            if (p == null) {
                continue;
            }

            if (HerstellerService.enthaeltHersteller(p, hersteller)) {
                res.add(p);
            }
        }

        return res;
    }

    /**
     * Druckt den Wartungsplan in einem kompakten Format.
     * <p>
     * Wichtige Ausgabe-Anforderung:
     * - Keine Minuten, sondern nur Stunden (Dezimalstunden).
     * <p>
     * Vorbedingung:
     * - plan != null
     * <p>
     * Nachbedingung:
     * - Der Plan wurde vollständig auf die Konsole geschrieben.
     *
     * @param plan Wartungsplan
     */
    private void druckeWartungsPlan(WartungsPlan plan) {

        out.druckeZeile(
                TXT_WARTUNGSPLAN
                        + TXT_SPACE
                        + plan.getHersteller()
                        + TXT_SPACE
                        + TXT_KLAMMER_AUF
                        + TXT_START_LABEL
                        + plan.getStartPark()
                        + TXT_KLAMMER_ZU
        );

        out.druckeZeile(TXT_GESAMTDAUER + TXT_DOPPELPUNKT_SPACE + ZeitFormat.formatDauer(plan.getGesamtStunden()) + TXT_STUNDEN);
        out.druckeZeile(TXT_WARTUNG + TXT_DOPPELPUNKT_SPACE + ZeitFormat.formatDauer(plan.getWartungStunden()) + TXT_STUNDEN);
        out.druckeZeile(TXT_FAHRT + TXT_DOPPELPUNKT_SPACE + ZeitFormat.formatDauer(plan.getFahrtStunden()) + TXT_STUNDEN);
        out.druckeZeile(TXT_LEER);

        for (TagesPlan tag : plan.getTage()) {
            out.druckeZeile(TXT_TAG_PREFIX + tag.getTagNr() + TXT_DOPPELPUNKT);

            for (WartungsAktion a : tag.getAktionen()) {
                String start = ZeitFormat.formatUhr(a.getStartUhr());
                String ende = ZeitFormat.formatUhr(a.getEndeUhr());

                out.druckeZeile(
                        TXT_EINRUECKUNG_ZWEI
                                + start
                                + TXT_ZEITSPANNE_TRENNER
                                + ende
                                + TXT_UHR
                                + TXT_DOPPELPUNKT_SPACE
                                + a.getBeschreibung()
                );
            }

            out.druckeZeile(TXT_LEER);
        }
    }
}
