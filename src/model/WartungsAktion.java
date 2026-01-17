package model;

import res.Konstanten;

/**
 * Modellklasse für eine einzelne Aktion im Wartungsplan.
 * <p>
 * Eine Aktion ist entweder Wartung an einem Windpark oder eine Fahrt.
 */
public class WartungsAktion {

    private final float startUhr;
    private final float endeUhr;
    private final String beschreibung;

    /**
     * Erstellt eine neue Aktion.
     * <p>
     * Vorbedingung:
     * - beschreibung != null
     * - startUhr >= 0
     * - endeUhr >= startUhr
     * <p>
     * Nachbedingung:
     * - Objekt ist initialisiert und unveränderlich.
     *
     * @param startUhr Startzeit in Stunden
     * @param endeUhr Endzeit in Stunden (>= startUhr)
     * @param beschreibung Beschreibung
     */
    public WartungsAktion(float startUhr, float endeUhr, String beschreibung) {


        this.startUhr = startUhr;
        this.endeUhr = endeUhr;
        this.beschreibung = beschreibung;
    }

    public float getStartUhr() {
        return startUhr;
    }

    public float getEndeUhr() {
        return endeUhr;
    }

    public String getBeschreibung() {
        return beschreibung;
    }
}
