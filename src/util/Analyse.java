package util;

import model.GeoPosition;
import model.WindPark;
import res.Konstanten;

import java.util.List;

/**
 * Service für Teilaufgabe 4:
 * - südlichste Anlage
 * - höchste Gesamtleistung
 * - meisten Windräder
 * - Summe Gesamtleistung
 */
public class Analyse {

    private Analyse() {
        // Utility-Klasse: keine Instanzen
    }

    /**
     * Findet den südlichsten Windpark (kleinster Breitengrad).
     * <p>
     * Vorbedingung:
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist entweder null (wenn keine Koordinaten existieren),
     *   oder ein Element aus parks.
     *
     * @param parks Liste von Windparks
     * @return südlichster Park oder null
     */
    public static WindPark findeSuedlichstenPark(List<WindPark> parks) {


        WindPark suedlichster = null;

        for (WindPark p : parks) {
            GeoPosition pos = p.getGeoPosition();
            if (pos == null) {
                continue;
            }

            if (suedlichster == null) {
                suedlichster = p;
                continue;
            }

            if (pos.getBreitengrad() < suedlichster.getGeoPosition().getBreitengrad()) {
                suedlichster = p;
            }
        }

        return suedlichster;
    }

    /**
     * Findet den Windpark mit der höchsten Gesamtleistung.
     * <p>
     * Vorbedingung:
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist entweder null (wenn keine Leistung bekannt),
     *   oder Element aus parks.
     *
     * @param parks Liste von Windparks
     * @return stärkster Park oder null
     */
    public static WindPark findeHoechsteLeistung(List<WindPark> parks) {

        WindPark bester = null;

        for (WindPark p : parks) {
            Float leistung = p.getGesamtleistungMW();
            if (leistung == null) {
                continue;
            }

            if (bester == null) {
                bester = p;
                continue;
            }

            if (leistung > bester.getGesamtleistungMW()) {
                bester = p;
            }
        }

        return bester;
    }

    /**
     * Findet den Windpark mit den meisten Windrädern.
     * <p>
     * Vorbedingung:
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist entweder null (wenn keine Anzahl bekannt),
     *   oder Element aus parks.
     *
     * @param parks Liste von Windparks
     * @return Park mit meisten Rädern oder null
     */
    public static WindPark findeMeistenRaeder(List<WindPark> parks) {

        WindPark meist = null;

        for (WindPark p : parks) {
            Integer raeder = p.getAnzahlGesamt();
            if (raeder == null) {
                continue;
            }

            if (meist == null) {
                meist = p;
                continue;
            }

            if (raeder > meist.getAnzahlGesamt()) {
                meist = p;
            }
        }

        return meist;
    }

    /**
     * Summiert alle bekannten Gesamtleistungen.
     * <p>
     * Vorbedingung:
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Rückgabe >= 0 (wenn keine negativen Werte in der Datenquelle vorkommen)
     *
     * @param parks Liste von Windparks
     * @return Summe (nur bekannte Werte)
     */
    public static float summeAllerLeistungen(List<WindPark> parks) {


        float summe = Konstanten.MIN_LEISTUNG_MW;

        for (WindPark p : parks) {
            Float leistung = p.getGesamtleistungMW();
            if (leistung == null) {
                continue;
            }
            summe += leistung;
        }

        return summe;
    }
}
