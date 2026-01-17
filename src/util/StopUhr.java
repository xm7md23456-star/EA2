package util;

import res.Konstanten;

/**
 * Einfache Stoppuhr zur Messung von Zeitspannen.
 * <p>
 * Idee:
 * - Beim Erzeugen wird ein Startzeitpunkt gespeichert.
 * - Bei jeder Messung wird die vergangene Zeit in Millisekunden geliefert
 *   und die Startzeit automatisch auf "jetzt" gesetzt.
 */
public final class StopUhr {

    /** Startzeitpunkt in Nanosekunden. */
    private long startNano;

    /**
     * Erstellt eine neue Stoppuhr und speichert den Startzeitpunkt.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Die Stoppuhr ist startbereit (Startzeitpunkt gespeichert).
     */
    public StopUhr() {
        this.startNano = System.nanoTime();
    }

    /**
     * Liefert die Zeit seit dem letzten Abruf in Millisekunden
     * und setzt den Startzeitpunkt anschließend auf "jetzt".
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe >= 0.
     * - Startzeitpunkt wurde auf den Zeitpunkt des Aufrufs aktualisiert.
     *
     * @return vergangene Zeit in Millisekunden
     */
    public long messeUndStarteNeu() {
        long jetzt = System.nanoTime();
        long vergangenNano = jetzt - startNano;
        long vergangenMs = vergangenNano / Konstanten.CONVERSION_NANO_TO_MILLI;
        startNano = jetzt;
        return vergangenMs;
    }
}
