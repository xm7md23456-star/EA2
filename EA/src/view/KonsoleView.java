package view;

import model.WindPark;
import res.TextKonstanten;

import java.util.List;

/**
 * View-Klasse für Konsolen-Ausgaben (reines Ausgeben, keine Berechnung).
 *
 * Prinzip:
 * - Diese Klasse darf NICHT rechnen und NICHT sortieren.
 * - Sie formatiert nur Ausgabe.
 *
 * Vorbedingung: -
 * Nachbedingung: -
 */
public final class KonsoleView implements TextKonstanten {

    /**
     * Gibt einen Titelblock aus.
     *
     * Vorbedingung:
     * - titel != null
     *
     * Nachbedingung:
     * - Der Titelblock wurde auf der Konsole ausgegeben.
     *
     * @param titel Titeltext
     */
    public void druckeTitel(String titel) {
        // Design by Contract: Eingabe darf nicht null sein.
        assert titel != null : "titel darf nicht null sein";

        // Strukturierte Ausgabe für bessere Lesbarkeit.
        System.out.println(TXT_TRENNLINIE);
        System.out.println(titel);
        System.out.println(TXT_TRENNLINIE);
    }

    /**
     * Gibt eine Abschnittsüberschrift aus.
     *
     * Vorbedingung:
     * - text != null
     *
     * Nachbedingung:
     * - Die Überschrift ist ausgegeben.
     *
     * @param text Überschrift
     */
    public void druckeAbschnitt(String text) {
        assert text != null : "text darf nicht null sein";
        System.out.println();
        System.out.println(TXT_TRENNLINIE);
        System.out.println(text);
        System.out.println(TXT_TRENNLINIE);
    }

    /**
     * Gibt eine Zeitmessung aus.
     *
     * Vorbedingung:
     * - label != null
     * - zeitMs >= 0
     *
     * Nachbedingung:
     * - Eine Zeile mit Zeitinformation ist ausgegeben.
     *
     * @param label Beschreibung
     * @param zeitMs Zeit in Millisekunden
     */
    public void druckeZeit(String label, long zeitMs) {
        assert label != null : "label darf nicht null sein";
        assert zeitMs >= 0 : "zeitMs muss >= 0 sein";
        System.out.println(label + ": " + zeitMs + " ms");
    }

    /**
     * Gibt eine Liste von Meldungen aus (z.B. Koordinaten-Korrekturen).
     *
     * Vorbedingung:
     * - meldungen != null
     *
     * Nachbedingung:
     * - Alle Meldungen sind ausgegeben (falls vorhanden).
     *
     * @param meldungen Meldungsliste
     */
    public void druckeMeldungen(List<String> meldungen) {
        assert meldungen != null : "meldungen darf nicht null sein";

        // Wenn keine Meldungen existieren, geben wir nichts weiter aus,
        // damit die Konsole nicht zugemüllt wird.
        if (meldungen.isEmpty()) {
            return;
        }

        // Jede Meldung einzeln ausgeben, damit sie klar lesbar ist.
        for (String m : meldungen) {
            System.out.println(" - " + m);
        }
    }

    /**
     * Gibt einige Beispiel-Windparks aus (z.B. Top 5).
     *
     * Vorbedingung:
     * - parks != null
     * - maxAnzahl >= 0
     *
     * Nachbedingung:
     * - Bis zu maxAnzahl Einträge wurden ausgegeben.
     *
     * @param parks Liste von Windparks
     * @param maxAnzahl maximale Anzahl auszugebender Elemente
     */
    public void druckeBeispiele(List<WindPark> parks, int maxAnzahl) {
        assert parks != null : "parks darf nicht null sein";
        assert maxAnzahl >= 0 : "maxAnzahl muss >= 0 sein";

        // Wir geben bewusst nur wenige Beispiele aus,
        // weil 8909 Datensätze sonst die Konsole unbenutzbar machen.
        int grenze = Math.min(maxAnzahl, parks.size());
        for (int i = 0; i < grenze; i++) {
            System.out.println(" * " + parks.get(i).getKurzInfo());
        }
    }

    /**
     * Gibt eine einfache Textzeile aus.
     *
     * Vorbedingung:
     * - text != null
     *
     * Nachbedingung:
     * - text ist ausgegeben.
     *
     * @param text Text
     */
    public void druckeZeile(String text) {
        assert text != null : "text darf nicht null sein";
        System.out.println(text);
    }
}
