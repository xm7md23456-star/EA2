package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Diese Klasse repräsentiert einen Windpark mit seinen Daten.
 * Ein Windpark kann aus mehreren Turbinen-Gruppen bestehen (z.B. bei Erweiterungen).
 *
 * @author [Name]
 */
public class WindPark {
    // Eindeutige ID des Windparks (aus CSV)
    private final int objectId;
    // Name des Windparks
    private final String name;
    // Baujahr (erstes Inbetriebnahmejahr des Windparks)
    private String baujahr;
    // Gesamtleistung des Windparks in MW (falls bekannt)
    private Double gesamtleistungMW;
    // Gesamtanzahl der Windräder des Windparks (falls bekannt)
    private Integer anzahlGesamt;
    // Ort/Gemeinde des Windparks
    private String ort;
    // Landkreis (Verwaltungseinheit) des Windparks
    private String landkreis;
    // Geographische Position (Breiten- und Längengrad)
    private model.GeoPosition geoPosition;
    // Projektierer / Betreiber des Windparks
    private String betreiber;
    // Bemerkungen (z.B. besondere Ereignisse)
    private String bemerkungen;
    // Liste der Turbinen-Gruppen in diesem Windpark
    private final List<model.TurbinenGruppe> turbinenGruppen = new ArrayList<>();

    /**
     * Konstruktor für einen Windpark.
     *
     * Vorbedingung:
     *  - name ist nicht null.
     *  - geoPosition kann null sein, falls unbekannt.
     * Nachbedingung:
     *  - Ein Windpark-Objekt mit den gegebenen Basisdaten wird erstellt.
     *
     * @param objectId       eindeutige ID (OBJECTID aus CSV)
     * @param name           Name des Windparks
     * @param baujahr        Baujahr/ Inbetriebnahme (als String, ggf. leer)
     * @param gesamtleistungMW Gesamtleistung in MW (kann null sein, falls nicht angegeben)
     * @param anzahlGesamt   Gesamtanzahl der Windräder (kann null sein)
     * @param ort            Ort des Windparks (kann leer sein)
     * @param landkreis      Landkreis des Windparks (kann leer sein)
     * @param geoPosition    Geo-Koordinaten des Windparks (kann null sein)
     * @param betreiber      Betreiber (kann leer sein)
     * @param bemerkungen    Bemerkungen (kann leer sein)
     */
    public WindPark(int objectId, String name, String baujahr, Double gesamtleistungMW,
                    Integer anzahlGesamt, String ort, String landkreis,
                    model.GeoPosition geoPosition, String betreiber, String bemerkungen) {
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
     *
     * Vorbedingung:
     *  - gruppe != null
     * Nachbedingung:
     *  - Die Liste der Turbinen-Gruppen enthält die neue Gruppe.
     *
     * @param gruppe die hinzuzufügende TurbinenGruppe
     */
    public void fuegeTurbinenGruppeHinzu(TurbinenGruppe gruppe) {
        if (gruppe == null) {
            throw new IllegalArgumentException("Gruppe darf nicht null sein!");
        }
        turbinenGruppen.add(gruppe);
    }

    /**
     * Gibt die eindeutige Objekt-ID zurück.
     * Vorbedingung: -
     * Nachbedingung: Rückgabe ist die ID.
     * @return objectId des Windparks
     */
    public int getObjectId() {
        return objectId;
    }

    /**
     * Gibt den Namen des Windparks zurück.
     * @return Name des Windparks
     */
    public String getName() {
        return name;
    }

    /**
     * Gibt das Baujahr (erste Inbetriebnahme) zurück.
     * @return Baujahr (kann String leer oder null sein, falls unbekannt)
     */
    public String getBaujahr() {
        return baujahr;
    }

    /**
     * Setzt das Baujahr, falls es ergänzt werden muss.
     * @param baujahr neues Baujahr
     */
    public void setBaujahr(String baujahr) {
        this.baujahr = baujahr;
    }

    /**
     * Gibt die Gesamtleistung (MW) zurück.
     * @return Gesamtleistung in MW (oder null, falls unbekannt)
     */
    public Double getGesamtleistungMW() {
        return gesamtleistungMW;
    }

    /**
     * Setzt die Gesamtleistung (MW) für diesen Windpark.
     * @param gesamtleistungMW neue Gesamtleistung in MW
     */
    public void setGesamtleistungMW(Double gesamtleistungMW) {
        this.gesamtleistungMW = gesamtleistungMW;
    }

    /**
     * Gibt die Gesamtanzahl der Windräder zurück.
     * @return Anzahl der Windräder (oder null, falls unbekannt)
     */
    public Integer getAnzahlGesamt() {
        return anzahlGesamt;
    }

    /**
     * Setzt die Gesamtanzahl der Windräder.
     * @param anzahlGesamt neue Gesamtanzahl der Windräder
     */
    public void setAnzahlGesamt(Integer anzahlGesamt) {
        this.anzahlGesamt = anzahlGesamt;
    }

    /**
     * Gibt den Ort des Windparks zurück.
     * @return Ort (String, evtl. leer)
     */
    public String getOrt() {
        return ort;
    }

    /**
     * Setzt den Ort des Windparks.
     * @param ort Ort-Name
     */
    public void setOrt(String ort) {
        this.ort = ort;
    }

    /**
     * Gibt den Landkreis (Bezirk) zurück.
     * @return Landkreis (String, evtl. leer)
     */
    public String getLandkreis() {
        return landkreis;
    }

    /**
     * Setzt den Landkreis des Windparks.
     * @param landkreis Landkreis-Kürzel oder Name
     */
    public void setLandkreis(String landkreis) {
        this.landkreis = landkreis;
    }

    /**
     * Gibt die Geo-Position (Breiten- und Längengrad) zurück.
     * @return GeoPosition des Windparks (oder null, falls keine Koordinate gesetzt)
     */
    public model.GeoPosition getGeoPosition() {
        return geoPosition;
    }

    /**
     * Setzt die Geo-Position (Koordinate) des Windparks.
     * @param geoPosition neue GeoPosition
     */
    public void setGeoPosition(model.GeoPosition geoPosition) {
        this.geoPosition = geoPosition;
    }

    /**
     * Gibt den Betreiber/Projektierer zurück.
     * @return Betreiber (String, evtl. leer)
     */
    public String getBetreiber() {
        return betreiber;
    }

    /**
     * Setzt den Betreiber/Projektierer.
     * @param betreiber Betreibername
     */
    public void setBetreiber(String betreiber) {
        this.betreiber = betreiber;
    }

    /**
     * Gibt die Bemerkungen zurück.
     * @return Bemerkungen-Text (String, evtl. leer)
     */
    public String getBemerkungen() {
        return bemerkungen;
    }

    /**
     * Setzt den Bemerkungen-Text.
     * @param bemerkungen neue Bemerkungen
     */
    public void setBemerkungen(String bemerkungen) {
        this.bemerkungen = bemerkungen;
    }

    /**
     * Gibt die Liste der Turbinen-Gruppen zurück.
     * @return unveränderliche Liste der TurbinenGruppe-Objekte
     */
    public List<TurbinenGruppe> getTurbinenGruppen() {
        return new ArrayList<>(turbinenGruppen);
    }

    /**
     * Erzeugt eine leserliche Kurzbeschreibung des Windparks.
     * @return String mit Name, Ort, Landkreis, Gesamtleistung und Anzahl
     */
    public String getKurzInfo() {
        String ortInfo = (ort != null && !ort.isEmpty() ? ort : "unbekannt");
        String landkreisInfo = (landkreis != null && !landkreis.isEmpty() ? landkreis : "unbekannt");
        String leistungInfo = (gesamtleistungMW != null ? String.format("%.2f MW", gesamtleistungMW) : "unbekannt MW");
        String anzahlInfo = (anzahlGesamt != null ? anzahlGesamt + " Windräder" : "unbekannte Anzahl Windräder");
        return String.format("%s (%s, %s) – %s, %s", name, ortInfo, landkreisInfo, leistungInfo, anzahlInfo);
    }

    @Override
    public String toString() {
        // Vollständige Darstellung mit allen Attributen und Gruppen
        return "Windpark{ID=" + objectId +
                ", Name='" + name + '\'' +
                ", Baujahr='" + baujahr + '\'' +
                ", GesamtleistungMW=" + gesamtleistungMW +
                ", AnzahlGesamt=" + anzahlGesamt +
                ", Ort='" + ort + '\'' +
                ", Landkreis='" + landkreis + '\'' +
                ", Position=" + geoPosition +
                ", Betreiber='" + betreiber + '\'' +
                ", Bemerkungen='" + bemerkungen + '\'' +
                ", TurbinenGruppen=" + turbinenGruppen + '}';
    }
}
