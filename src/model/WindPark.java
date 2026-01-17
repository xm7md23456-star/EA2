package model;

import res.TextKonstanten;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Diese Klasse repräsentiert einen Windpark mit seinen Stammdaten.
 * <p>
 * Ein Windpark kann aus mehreren Turbinen-Gruppen bestehen (z.B. bei Erweiterungen).
 */
public class WindPark implements TextKonstanten {

    private final int objectId;
    private final String name;

    private String baujahr;
    private Float gesamtleistungMW;
    private Integer anzahlGesamt;
    private String ort;
    private String landkreis;
    private GeoPosition geoPosition;
    private String betreiber;
    private String bemerkungen;

    private final List<TurbinenGruppe> turbinenGruppen = new ArrayList<>();

    /**
     * Erstellt einen Windpark.
     * <p>
     * Vorbedingung:
     * - name != null
     * <p>
     * Nachbedingung:
     * - Das Objekt ist initialisiert.
     *
     * @param objectId eindeutige ID (OBJECTID aus CSV)
     * @param name Name des Windparks
     * @param baujahr Baujahr/Inbetriebnahme (kann null sein)
     * @param gesamtleistungMW Gesamtleistung in MW (kann null sein)
     * @param anzahlGesamt Gesamtanzahl der Windräder (kann null sein)
     * @param ort Ort/Gemeinde (kann null sein)
     * @param landkreis Landkreis (kann null sein)
     * @param geoPosition Koordinaten (kann null sein)
     * @param betreiber Betreiber (kann null sein)
     * @param bemerkungen Bemerkungen (kann null sein)
     */
    public WindPark(int objectId,
                    String name,
                    String baujahr,
                    Float gesamtleistungMW,
                    Integer anzahlGesamt,
                    String ort,
                    String landkreis,
                    GeoPosition geoPosition,
                    String betreiber,
                    String bemerkungen) {


        this.objectId = objectId;
        this.name = name;
        this.baujahr = baujahr;
        this.gesamtleistungMW = gesamtleistungMW;
        this.anzahlGesamt = anzahlGesamt;
        this.ort = ort;
        this.landkreis = landkreis;
        this.geoPosition = geoPosition;
        this.betreiber = betreiber;
        this.bemerkungen = bemerkungen;
    }

    /**
     * Fügt dem Windpark eine Turbinen-Gruppe hinzu.
     * <p>
     * Vorbedingung:
     * - gruppe != null
     * <p>
     * Nachbedingung:
     * - Die interne Liste enthält die Gruppe.
     *
     * @param gruppe Turbinen-Gruppe
     */
    public void fuegeTurbinenGruppeHinzu(TurbinenGruppe gruppe) {
        if (gruppe == null) {
            throw new IllegalArgumentException(TXT_FEHLER_TURBINENGRUPPE_NULL);
        }
        turbinenGruppen.add(gruppe);
    }

    public int getObjectId() {
        return objectId;
    }

    public String getName() {
        return name;
    }

    public String getBaujahr() {
        return baujahr;
    }

    public void setBaujahr(String baujahr) {
        this.baujahr = baujahr;
    }

    public Float getGesamtleistungMW() {
        return gesamtleistungMW;
    }

    public void setGesamtleistungMW(Float gesamtleistungMW) {
        this.gesamtleistungMW = gesamtleistungMW;
    }

    public Integer getAnzahlGesamt() {
        return anzahlGesamt;
    }

    public void setAnzahlGesamt(Integer anzahlGesamt) {
        this.anzahlGesamt = anzahlGesamt;
    }

    public String getOrt() {
        return ort;
    }

    public void setOrt(String ort) {
        this.ort = ort;
    }

    public String getLandkreis() {
        return landkreis;
    }

    public void setLandkreis(String landkreis) {
        this.landkreis = landkreis;
    }

    public GeoPosition getGeoPosition() {
        return geoPosition;
    }

    public void setGeoPosition(GeoPosition geoPosition) {
        this.geoPosition = geoPosition;
    }

    public String getBetreiber() {
        return betreiber;
    }

    public void setBetreiber(String betreiber) {
        this.betreiber = betreiber;
    }

    public String getBemerkungen() {
        return bemerkungen;
    }

    public void setBemerkungen(String bemerkungen) {
        this.bemerkungen = bemerkungen;
    }

    /**
     * Gibt die Turbinen-Gruppen unveränderlich zurück.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe ist unveränderlich.
     *
     * @return Turbinen-Gruppen
     */
    public List<TurbinenGruppe> getTurbinenGruppen() {
        return Collections.unmodifiableList(new ArrayList<>(turbinenGruppen));
    }

    /**
     * Erzeugt eine kompakte Kurzbeschreibung für die Ausgabe.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe ist nicht null.
     *
     * @return Kurzinfo
     */
    public String getKurzInfo() {
        String ortInfo = (ort != null && !ort.isEmpty()) ? ort : TXT_UNBEKANNT;
        String landkreisInfo = (landkreis != null && !landkreis.isEmpty()) ? landkreis : TXT_UNBEKANNT;

        String leistungInfo = (gesamtleistungMW != null)
                ? String.format(FMT_MW_ZWEI_NACHKOMMA, gesamtleistungMW)
                : TXT_UNBEKANNT_MW;

        String anzahlInfo = (anzahlGesamt != null)
                ? anzahlGesamt + TXT_WINDRAEDER_SUFFIX
                : TXT_UNBEKANNT_ANZAHL_WINDRAEDER;

        return String.format(FMT_WINDPARK_KURZINFO, name, ortInfo, landkreisInfo, leistungInfo, anzahlInfo);
    }




    /**
     * Liefert eine vollständige Darstellung (Debug/Hilfszwecke).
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
        return String.format(
                FMT_WINDPARK_TOSTRING,
                objectId,
                name,
                baujahr,
                gesamtleistungMW,
                anzahlGesamt,
                ort,
                landkreis,
                geoPosition,
                betreiber,
                bemerkungen,
                turbinenGruppen
        );
    }
}
