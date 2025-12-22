package control;

import model.*;
import res.TextKonstanten;
import util.*;
import view.KonsoleView;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Ablaufcontroller der EA.
 *
 * Aufgabe:
 * - Steuert die Reihenfolge der Teilaufgaben 1–6.
 * - Ruft Services auf.
 * - Nutzt Views für Ein-/Ausgabe.
 *
 * WICHTIG:
 * - Hier steckt Steuerlogik, aber KEINE komplizierten Berechnungsdetails.
 * - Berechnungen gehören in Services (Single Responsibility).
 *
 * Vorbedingung: -
 * Nachbedingung: -
 */
public final class EaAblaufController implements TextKonstanten {

    // Views: Ausgabe und Eingabe
    private final KonsoleView out = new KonsoleView();

    // Services: getrennte Verantwortlichkeiten

    // Bestehender Controller von dir (wird NICHT verändert!)
    private final WindparkController windparkController = new WindparkController();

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

        // ===== Titel =====
        out.druckeTitel(TXT_TITEL);

        // StopUhr misst Zeiten zwischen den Schritten.
        StopUhr uhr = new StopUhr();

        // Diese Liste wird durch alle Teilaufgaben gereicht.
        List<WindPark> parks;

        // ===== Teilaufgabe 1 + 2 (Laden + Koordinatenkorrektur läuft bei dir im Controller bereits) =====
        out.druckeAbschnitt(TXT_T1);

        try {
            parks = windparkController.ladeWindparks();
        } catch (IOException e) {
            // Fehlerausgabe (ohne GUI) und Abbruch.
            out.druckeZeile("Fehler beim Lesen der CSV-Datei: " + e.getMessage());
            out.druckeZeile(TXT_ENDE);
            return;
        }

        out.druckeZeit("Zeit CSV-Laden (inkl. Parsing)", uhr.getTimeSinceLastMethodCall());
        out.druckeZeile("Anzahl eingelesener Datensätze: " + parks.size());

        // Hinweis:
        // In deinem WindparkController wird GeoKorrekturService bereits aufgerufen.
        // (Das ist Teilaufgabe 2) – wir führen hier nur eine strukturierte Ausgabe fort.
        out.druckeAbschnitt(TXT_T2);
        System.out.println(GeoKorrekturService.korrigiereKoordinaten(parks));
        GeoKorrekturService.korrigiereKoordinaten(parks);
        parks = DoppelteWindpark.entferneRedundanteWindpark(parks);
        out.druckeZeile("Koordinaten-Korrektur wurde beim Laden ausgeführt (siehe GeoKorrekturService).");
        out.druckeZeit("Zeit seit letzter Messung", uhr.getTimeSinceLastMethodCall());

        // ===== Teilaufgabe 3: Sortieren =====
        out.druckeAbschnitt(TXT_T3);

        // Wir demonstrieren mehrere Sortierungen sinnvoll.
        // Wichtig: Wir sortieren Kopien, damit die Original-Reihenfolge nicht “kaputt” geht.
        List<WindPark> nachOrt = Sortierung.sortiereNachOrtDannName(parks);
        out.druckeZeit("Zeit Sortierung (Ort + Name)", uhr.getTimeSinceLastMethodCall());
        out.druckeZeile("Beispiele (Ort + Name):");
        out.druckeBeispiele(nachOrt, Sortierung.getBeispielAnzahl());

        List<WindPark> nachLeistung = Sortierung.sortiereNachLeistung(parks);
        out.druckeZeit("Zeit Sortierung (Leistung absteigend)", uhr.getTimeSinceLastMethodCall());
        out.druckeZeile("Top-Beispiele (Leistung):");
        out.druckeBeispiele(nachLeistung, Sortierung.getBeispielAnzahl());


        // ===== Teilaufgabe 4: Analyse =====
        out.druckeAbschnitt(TXT_T4);

        WindPark suedlich = Analyse.findesuedlichstenPark(parks);
        WindPark staerkster = Analyse.findeHoechsteLeistung(parks);
        WindPark meisten = Analyse.findeMeistenRaeder(parks);
        double summe = Analyse.summeAllerLeistung(parks);

        out.druckeZeit("Zeit Analyse (4 Methoden)", uhr.getTimeSinceLastMethodCall());
        out.druckeZeile("Südlichster: " + (suedlich != null ? suedlich.getKurzInfo() : "nicht bestimmbar"));
        out.druckeZeile("Höchste Gesamtleistung: " + (staerkster != null ? staerkster.getKurzInfo() : "nicht bestimmbar"));
        out.druckeZeile("Meiste Windräder: " + (meisten != null ? meisten.getKurzInfo() : "nicht bestimmbar"));
        out.druckeZeile("Summe bekannter Gesamtleistungen: " + String.format("%.2f MW", summe));
        System.out.println();



        // Aufgabe 5
        System.out.println("hier aufgabe 5");
        GraphService graphService = new GraphService();
        //graphService.ergaenzeLeistung(parks ,graphService.baueGraph(parks));
        System.out.println(graphService.ergaenzeLeistung(parks ,graphService.baueGraph(parks)));
        out.druckeZeit("Zeit 5", uhr.getTimeSinceLastMethodCall());

    }
}