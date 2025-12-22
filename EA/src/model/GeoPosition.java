package model;

/**
  * Diese klasse representiert eine geographische Position mit
  * Breitengrad und Laengengrad
 */


public class GeoPosition {

    // Breitengrad in Dezimalgrad
    private final double breitengrad;

    // Lagenengrad in Dezimalgrad
    private final double laengengrad;


    /**
     * Konstrukor
     *
     * Vorbed.:
     *  - breitengrad liegt im Interval [-90; 90]
     *  - laengengrad liegt im Interval [-180; 180]
     *
     *  Nachbed.:
     *  - Objekt ist unveranderlich (immutable)
     */

    public GeoPosition(double breitengrad, double laengengrad) {
        this.breitengrad = breitengrad;
        this.laengengrad = laengengrad;
    }

    public double getLaengengrad() {
        return laengengrad;
    }

    public double getBreitengrad() {
        return breitengrad;
    }

    @Override
    public String toString() {
        return String.format("GeoPosition(%.6f,%.6f)", breitengrad, laengengrad);

    }
}
