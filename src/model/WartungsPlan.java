package model;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Ergebnisobjekt der Wartungsplanung (Teilaufgabe 6).
 * <p>
 * Enthält Tagespläne und aggregierte Zeiten.
 */
public final class WartungsPlan {

    private final String hersteller;
    private final String startPark;
    private final List<TagesPlan> tage = new ArrayList<>();

    private float wartungStunden;
    private float fahrtStunden;

    /**
     * Erstellt einen neuen Wartungsplan.
     * <p>
     * Vorbedingung:
     * - hersteller != null
     * - startPark != null
     * <p>
     * Nachbedingung:
     * - Objekt ist initialisiert.
     *
     * @param hersteller Herstellername
     * @param startPark Startpark-Bezeichnung
     */
    public WartungsPlan(String hersteller, String startPark) {

        this.hersteller = hersteller;
        this.startPark = startPark;
    }

    /**
     * Fügt einen Tagesplan hinzu.
     * <p>
     * Vorbedingung:
     * - tag != null
     * <p>
     * Nachbedingung:
     * - tag ist in der internen Liste enthalten.
     *
     * @param tag Tagesplan
     */
    public void fuegeTagHinzu(TagesPlan tag) {
        tage.add(tag);
    }

    /**
     * Addiert Wartungsstunden.
     * <p>
     * Vorbedingung:
     * - stunden >= 0
     * <p>
     * Nachbedingung:
     * - wartungStunden ist um stunden erhöht.
     *
     * @param stunden Stunden
     */
    public void addWartung(float stunden) {

        wartungStunden += stunden;
    }

    /**
     * Addiert Fahrstunden.
     * <p>
     * Vorbedingung:
     * - stunden >= 0
     * <p>
     * Nachbedingung:
     * - fahrtStunden ist um stunden erhöht.
     *
     * @param stunden Stunden
     */
    public void addFahrt(float stunden) {

        fahrtStunden += stunden;
    }

    public String getHersteller() {
        return hersteller;
    }

    public String getStartPark() {
        return startPark;
    }

    public List<TagesPlan> getTage() {
        return Collections.unmodifiableList(tage);
    }

    public float getWartungStunden() {
        return wartungStunden;
    }

    public float getFahrtStunden() {
        return fahrtStunden;
    }

    /**
     * Liefert die Gesamtdauer (Wartung + Fahrt).
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe >= 0
     *
     * @return Gesamtstunden
     */
    public float getGesamtStunden() {
        return wartungStunden + fahrtStunden;
    }
}
