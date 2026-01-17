package model;

import res.TextKonstanten;


/**
 * Modellklasse für eine geographische Position.
 * <p>
 * Eine Position besteht aus Breitengrad und Längengrad in Dezimalgrad.
 */
public class GeoPosition implements TextKonstanten {

    private final float breitengrad;
    private final float laengengrad;

    /**
     * Erstellt eine neue geographische Position.
     * <p>
     * Vorbedingung:
     * -
     * <p>
     * Nachbedingung:
     * - Das Objekt ist unveränderlich initialisiert.
     *
     * @param breitengrad Breitengrad in Dezimalgrad
     * @param laengengrad Längengrad in Dezimalgrad
     */
    public GeoPosition(float breitengrad, float laengengrad) {
        this.breitengrad = breitengrad;
        this.laengengrad = laengengrad;
    }

    public float getBreitengrad() {
        return breitengrad;
    }

    public float getLaengengrad() {
        return laengengrad;
    }

    /**
     * Liefert eine lesbare Darstellung der Position.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe ist nicht null.
     *
     * @return String-Darstellung
     */
    @Override
    public String toString() {
        return String.format(FMT_GEO_POSITION, breitengrad, laengengrad);
    }
}
