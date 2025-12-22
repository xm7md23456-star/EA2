package util;

import model.WindPark;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Service für Teilaufgabe 3 (Sortieren).
 *
 * Idee:.
 * - Dieser Service erzeugt jeweils eine neue sortierte Liste,
 *   damit Originaldaten unverändert bleiben.
 */


public final class Sortierung {

    // Anzahl Beispiele, die wir ausgeben (damit Konsole nicht explodiert).
    private static final int BEISPIEL_ANZAHL = 5;

    /**
     * Gibt die Anzahl an Beispielausgaben zurück.
     *
     * Vorbedingung: -
     * Nachbedingung: Rückgabe >= 0
     *
     * @return Beispielanzahl
     */
    public static int getBeispielAnzahl() {
        return BEISPIEL_ANZAHL;
    }
    /**
     * Sortiert nach Ort (alphabetisch) und als zweites Kriterium nach Name.
     *
     * Vorbedingung:
     * - parks != null
     *
     * Nachbedingung:
     * - Rückgabe != null
     * - Rückgabe enthält genau dieselben Elemente wie parks (nur sortiert)
     *
     * @param parks Eingabeliste
     * @return neue sortierte Liste
     */
    public static List<WindPark> sortiereNachOrtDannName(List<WindPark> parks){
        List<WindPark> kopie = new ArrayList<>(parks);

        // Comparator:
        // 1) Ort alphabetisch
        // 2) Name alphabetisch

        kopie.sort(Comparator.
                comparing(WindPark::getOrt, Comparator.nullsLast(String::compareToIgnoreCase))
                        .thenComparing(WindPark::getName, Comparator.nullsLast(String::compareToIgnoreCase)));
        return kopie;
    }



    /**
     * Sortiert nach Gesamtleistung absteigend (null-Werte hinten).
     *
     * Vorbedingung:
     * - parks != null
     *
     * Nachbedingung:
     * - Rückgabe != null
     * - Elemente wie Eingabe, nur sortiert
     *
     * @param parks Eingabeliste
     * @return neue sortierte Liste
     */
    public static List<WindPark> sortiereNachLeistung(List<WindPark> parks){
        List<WindPark> kopie = new ArrayList<>(parks);

        kopie.sort(Comparator.comparing(WindPark::getGesamtleistungMW , Comparator.nullsLast(Double::compareTo)));
        return kopie;
    }



    /**
     * Sortiert nach Gesamtanzahl aufsteigend (null-Werte hinten).
     *
     * Vorbedingung:
     * - parks != null
     *
     * Nachbedingung:
     * - Rückgabe != null
     * - Elemente wie Eingabe, nur sortiert
     *
     * @param parks Eingabeliste
     * @return neue sortierte Liste
     */
    public List<WindPark> sortiereNachAnzahl(List<WindPark> parks){
        List<WindPark> kopie = new ArrayList<>(parks);

        kopie.sort(Comparator.comparing(WindPark::getAnzahlGesamt, Comparator.nullsLast(Integer::compareTo)));
        return kopie;
    }



}
