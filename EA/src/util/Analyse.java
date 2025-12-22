package util;

import model.WindPark;
import model.GeoPosition;

import java.util.List;


/**
 * Service für Teilaufgabe 4:
 * - südlichste Anlage
 * - höchste Gesamtleistung
 * - meisten Windräder
 * - Summe Gesamtleistung
 */

public final class Analyse {





    /**
     * Findet den südlichsten Windpark (kleinster Breitengrad).
     *
     * Vorbedingung:
     * - parks != null
     *
     * Nachbedingung:
     * - Rückgabe ist entweder null (wenn keine Koordinaten existieren),
     *   oder ein Element aus parks.
     *
     * @param parks Liste von Windparks
     * @return südlichster Park oder null
     */

    public static WindPark findesuedlichstenPark(List<WindPark> parks){

        WindPark suedliste = null;

        for (WindPark p : parks){

            GeoPosition pos = p.getGeoPosition();
            if (pos == null) continue;

            if (suedliste == null){

                suedliste = p;
                continue;
            }

            if (pos.getBreitengrad() < suedliste.getGeoPosition().getBreitengrad()){
                suedliste = p;
            }

        }
        return suedliste;
    }



    /**
     * Findet den Windpark mit der höchsten Gesamtleistung.
     *
     * Vorbedingung:
     * - parks != null
     *
     * Nachbedingung:
     * - Rückgabe ist entweder null (wenn keine Leistung bekannt),
     *   oder Element aus parks.
     *
     * @param parks Liste
     * @return stärkster Park oder null
     */

    public static WindPark findeHoechsteLeistung(List<WindPark> parks){
        WindPark bestLeistung  = null;

        for (WindPark p : parks){

            Double leistung = p.getGesamtleistungMW();

            if (leistung == null) continue;

            if (bestLeistung == null){
                bestLeistung = p;
                continue;
            }

            if (leistung > bestLeistung.getGesamtleistungMW()){
                bestLeistung = p;
            }
        }
        return bestLeistung;
    }

    /**
     * Findet den Windpark mit den meisten Windrädern.
     *
     * Vorbedingung:
     * - parks != null
     *
     * Nachbedingung:
     * - Rückgabe ist entweder null (wenn keine Anzahl bekannt),
     *   oder Element aus parks.
     *
     * @param parks Liste
     * @return Park mit meisten Rädern oder null
     */


    public static WindPark findeMeistenRaeder(List<WindPark> parks){
        WindPark meistRaeder = null;

        for (WindPark p : parks){

            Integer raeder = p.getAnzahlGesamt();

            if (raeder == null) continue;

            if (meistRaeder == null){
                meistRaeder = p;
                continue;
            }

            if (raeder > meistRaeder.getAnzahlGesamt()){
                meistRaeder = p;
            }
        }
        return meistRaeder;
    }


    /**
     * Summiert alle bekannten Gesamtleistungen.
     *
     * Vorbedingung:
     * - parks != null
     *
     * Nachbedingung:
     * - Rückgabe >= 0 (wenn keine negativen Werte in Datenquelle)
     *
     * @param parks Liste
     * @return Summe (nur bekannte Werte)
     */


    public static Double summeAllerLeistung(List<WindPark> parks){

        Double summeLeistung = 0.0;
        for (WindPark p : parks){

            Double leistung = p.getGesamtleistungMW();
            if (leistung == null) continue;

            summeLeistung += leistung;
        }
        return summeLeistung;
    }


}
