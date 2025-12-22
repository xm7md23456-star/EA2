package util;

import model.*;

import java.util.ArrayList;
import java.util.List;


/**
 * Utility-Klasse zur Prüfung und Korrektur von geografischen Koordinaten
 * von Windparks.
 *
 * Diese Klasse stellt ausschließlich statische Hilfsmethoden bereit
 * und besitzt keinen eigenen Zustand.
 *
 * Die Klasse darf nicht instanziiert werden.
 */


public final class GeoKorrekturService {
    /* =========================
     * Konstruktor
     * ========================= */

    /**
     * Privater Konstruktor, um die Instanziierung dieser Utility-Klasse
     * zu verhindern.
     * <p>
     * Vorbedingung: keine
     * Nachbedingung: Objekt kann nicht erzeugt werden
     */
    private GeoKorrekturService() {
        // absichtlich leer
    }


    /**
     * Prüft die Geo-Koordinaten aller Windparks und korrigiert
     * offensichtlich fehlerhafte Werte.
     * <p>
     * Fehlerhafte Koordinaten werden erkannt, wenn sie die erlaubten
     * geografischen Grenzwerte überschreiten. In diesem Fall wird
     * angenommen, dass die Werte versehentlich um den Faktor 1000
     * zu groß gespeichert wurden.
     * <p>
     * Beispiel:
     * 48815.0 -> 48.815
     * <p>
     * Vorbedingung:
     * - liste != null
     * <p>
     * Nachbedingung:
     * - Alle korrigierbaren Koordinaten in der Liste wurden angepasst
     * - Für jede Korrektur existiert eine Meldung in der Rückgabeliste
     *
     * @param windparks Liste der Windparks
     * @return Liste von Meldungen über durchgeführte Korrekturen
     */


    public static List<String> korrigiereKoordinaten(List<WindPark> windparks) {
        List<String> korrekturMeldungen = new ArrayList<>();

        for (WindPark wp : windparks) {
            GeoPosition geo = wp.getGeoPosition();
            if (geo == null) {
                continue;
            }
            double lat = geo.getBreitengrad();
            double lon = geo.getLaengengrad();

            boolean fehler = false;

            double neuLat = lat;
            double neuLon = lon;

            /* -------------------------
             * Prüfung Breitengrad
             * ------------------------- */

            if (Math.abs(lat) > 90.0) {
                neuLat = lat / 1000.0;
                fehler = true;
            }

            /* -------------------------
             * Prüfung Längengrad
             * ------------------------- */
            if (Math.abs(lon) > 180.0) {
                neuLon = lon / 1000.0;
                fehler = true;
            }
            if (fehler) {
                // korrektur vornehmen
                GeoPosition neueGeo = new GeoPosition(neuLat, neuLon);
                wp.setGeoPosition(neueGeo);

                // Meldung mit begründung erstellen
                String msg = String.format("Korrigierte Koordinate für Windpark '%s': (%.4f ; %.4f) -> (%.4f ; %.4f) [Faktor 1000 korrigiert]",
                        wp.getName(), lat, lon, neuLat, neuLon);
                korrekturMeldungen.add(msg);
            }
        }
        return korrekturMeldungen;

    }
}
