package util;

import model.GeoPosition;
import model.WindPark;
import res.Konstanten;
import res.TextKonstanten;

import java.util.ArrayList;
import java.util.List;

/**
 * Service für Teilaufgabe 2.
 * <p>
 * In den Daten sind Koordinaten teilweise fehlerhaft (z.B. 48815 statt 48.815).
 * Dieser Service korrigiert solche Werte nach einer einfachen Heuristik.
 */
public class GeoKorrekturService {

    /**
     * Privater Konstruktor, da es sich um eine Utility-Klasse handelt.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Es kann kein Objekt dieser Klasse erzeugt werden.
     */
    private GeoKorrekturService() {
        // absichtlich leer
    }

    /**
     * Prüft Koordinaten aller Parks und korrigiert offensichtlich fehlerhafte Werte.
     * <p>
     * Heuristik:
     * - Wenn |Breitengrad| > 90 oder |Längengrad| > 180,
     *   wird durch {Konstanten#KOORDINATEN_KORREKTUR_FAKTOR} geteilt.
     * <p>
     * Vorbedingung:
     * - parks != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist nicht null.
     * - Für jeden korrigierten Park enthält die Rückgabe eine Meldung.
     *
     * @param parks Liste der Parks
     * @return Liste von Meldungen zu Korrekturen
     */
    public static List<String> korrigiereKoordinaten(List<WindPark> parks) {

        List<String> meldungen = new ArrayList<>();

        for (WindPark wp : parks) {
            if (wp == null) {
                continue;
            }

            GeoPosition pos = wp.getGeoPosition();
            if (pos == null) {
                continue;
            }

            float altBreit = pos.getBreitengrad();
            float altLaeng = pos.getLaengengrad();

            float neuBreit = altBreit;
            float neuLaeng = altLaeng;

            boolean korrigiert = false;

            if (Math.abs(neuBreit) > Konstanten.MAX_BREITENGRAD_ABS) {
                neuBreit = neuBreit / Konstanten.KOORDINATEN_KORREKTUR_FAKTOR;
                korrigiert = true;
            }
            if (Math.abs(neuLaeng) > Konstanten.MAX_LAENGENGRAD_ABS) {
                neuLaeng = neuLaeng / Konstanten.KOORDINATEN_KORREKTUR_FAKTOR;
                korrigiert = true;
            }

            if (korrigiert) {
                wp.setGeoPosition(new GeoPosition(neuBreit, neuLaeng));

                String meldung = String.format(
                        TextKonstanten.FMT_KOORDINATEN_KORRIGIERT,
                        wp.getName(),
                        altBreit,
                        altLaeng,
                        neuBreit,
                        neuLaeng);
                meldungen.add(meldung);
            }
        }

        return meldungen;
    }
}
