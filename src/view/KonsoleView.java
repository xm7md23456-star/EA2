package view;

import model.WindPark;
import res.Konstanten;
import res.TextKonstanten;

import java.util.List;

/**
 * View-Klasse für Konsolen-Ausgaben (reines Ausgeben, keine Berechnung).
 * <p>
 * Prinzip:
 * - Diese Klasse darf NICHT rechnen, NICHT sortieren und NICHT filtern.
 * - Sie formatiert und schreibt ausschließlich Text auf die Konsole.
 * <p>
 * Vorbedingung: -
 * Nachbedingung: -
 */
public class KonsoleView implements TextKonstanten {

    /**
     * Gibt einen Titelblock aus.
     * <p>
     * Vorbedingung:
     * - titel != null
     * <p>
     * Nachbedingung:
     * - Der Titelblock wurde auf der Konsole ausgegeben.
     *
     * @param titel Titeltext
     */
    public void druckeTitel(String titel) {
        System.out.println(TXT_TRENNLINIE);
        System.out.println(titel);
        System.out.println(TXT_TRENNLINIE);
    }

    /**
     * Gibt eine Abschnittsüberschrift aus.
     * <p>
     * Vorbedingung:
     * - text != null
     * <p>
     * Nachbedingung:
     * - Die Überschrift wurde auf der Konsole ausgegeben.
     *
     * @param text Überschrift
     */
    public void druckeAbschnitt(String text) {

        System.out.println();
        System.out.println(TXT_TRENNLINIE);
        System.out.println(text);
        System.out.println(TXT_TRENNLINIE);
    }


    /**
     * Gibt die Anzahl der korrigierten Windparks aus
     * <p>
     * Vorbedingung:
     *  - anzahl > 0
     * <p>
     * Nachbedingung:
     *  - Eine Zeile mit der Anzahl der korrigierten Windparks ist ausgegeben.
     *
     * @param anzahl
     */
    public void druckeAnzahlKoordinaten(int anzahl) {

        System.out.println(TXT_TRENNLINIE);
        System.out.println(TextKonstanten.TXT_LABEL_ANZAHL_NACH_KORREKTUR  + anzahl);

    }



    /**
     * Gibt eine Zeitmessung aus.
     * <p>
     * Vorbedingung:
     * - label != null
     * - zeitMs >= 0
     * <p>
     * Nachbedingung:
     * - Eine Zeile mit Zeitinformation ist ausgegeben.
     *
     * @param label Beschreibung
     * @param zeitMs Zeit in Millisekunden
     */
    public void druckeZeit(String label, long zeitMs) {

        System.out.println(label + TXT_DOPPELPUNKT_SPACE + zeitMs + TXT_MS);
    }

    /**
     * Gibt eine Liste von Meldungen aus (z.B. Koordinaten-Korrekturen).
     * <p>
     * Vorbedingung:
     * - meldungen != null
     * <p>
     * Nachbedingung:
     * - Alle Meldungen sind ausgegeben (falls vorhanden).
     *
     * @param meldungen Meldungsliste
     */
    public void druckeMeldungen(List<String> meldungen) {


        if (meldungen.isEmpty()) {
            return;
        }

        for (String m : meldungen) {
            System.out.println(TXT_PREFIX_MELDUNG + m);
        }
    }

    /**
     * Gibt einige Beispiel-Windparks aus (z.B. Top-N).
     * <p>
     * Vorbedingung:
     * - parks != null
     * - maxAnzahl >= 0
     * <p>
     * Nachbedingung:
     * - Bis zu maxAnzahl Einträge wurden ausgegeben.
     *
     * @param parks Liste von Windparks
     * @param maxAnzahl maximale Anzahl auszugebender Elemente
     */
    public void druckeBeispiele(List<WindPark> parks, int maxAnzahl) {


        int grenze = Math.min(maxAnzahl, parks.size());

        for (int i = Konstanten.INDEX_START; i < grenze; i += Konstanten.INDEX_OFFSET_NAECHSTES) {
            System.out.println(TXT_PREFIX_BEISPIEL + parks.get(i).getKurzInfo());
        }
    }

    /**
     * Gibt eine einfache Textzeile aus.
     * <p>
     * Vorbedingung:
     * - text != null
     * <p>
     * Nachbedingung:
     * - text wurde auf der Konsole ausgegeben.
     *
     * @param text Text
     */
    public void druckeZeile(String text) {

        System.out.println(text);
    }
}
