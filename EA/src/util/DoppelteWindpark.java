package util;

import model.*;
import res.*;

import java.util.ArrayList;
import java.util.List;


/**
 * Service-Klasse zum Entfernen redundanter (doppelter) Windparks aus einer Liste.
 * Zwei Windparks gelten als Duplikate, wenn ihre Positionen maximal epsilonKm auseinander liegen.
 *
 * Idee: Datenqualität verbessern, doppelte Zählungen verhindern, Graph später kleiner/korrekter.
 */

public  class DoppelteWindpark implements Konstanten {


    private DoppelteWindpark() {

    }


    /**
     * Entfernt redundante Einträge (Duplikate) aus einer Windpark-Liste.
     * Wenn zwei Parks als identisch gelten, werden ihre Daten in einem Park zusammengeführt.
     *
     * Vorbedingung: liste != null
     * Nachbedingung: Rückgabe ist != null und enthält pro Standort höchstens einen Windpark.
     *
     * @param liste Liste der Windparks (kann Duplikate enthalten)
     * @return neue Liste ohne redundante Windparks
     */


    public static List<WindPark> entferneRedundanteWindpark(List<WindPark> liste) {

        List<WindPark> result = new ArrayList<>(liste);
        double eps = Konstanten.STANDARD_EPSILON_KM;
        for (int i = 0; i < result.size() ; i++) {
            WindPark wpA = result.get(i);
            GeoPosition posA = wpA.getGeoPosition();
            if (posA == null) continue;
            int j = i+1;
            while (j < result.size()){
                WindPark wpB = result.get(j);
                GeoPosition posB = wpB.getGeoPosition();
                if (posB == null) {
                    j++;
                    continue;
                }
                double dist = Graph.berechneDistanzKm(posA.getBreitengrad(), posA.getLaengengrad(),
                        posB.getBreitengrad(), posB.getLaengengrad());

                if (dist < eps) {

                    kombiniereWindparks(wpA, wpB);
                    result.remove(j);
                } else {
                    j++;
                }
            }
        }
        return result;

    }



    /**
     * Kombiniert die Daten von zwei redundanten Windparks (wpBasis und wpDuplikat).
     * Die Gruppen, Leistung und Anzahl von wpDuplikat werden in wpBasis eingearbeitet.
     *
     * Vorbedingung: Beide Windparks sind derselbe Standort (Duplikate).
     * Nachbedingung: wpBasis enthält die vereinigten Daten beider Windparks.
     *
     * @param wpBasis    der zu behaltende Windpark
     * @param wpDuplikat der zu entfernende Windpark, dessen Daten übernommen werden
     */

    public static void kombiniereWindparks(WindPark wpBasis, WindPark wpDuplikat){

        if ((wpBasis.getBaujahr() == null || wpBasis.getBaujahr().isEmpty()) && wpDuplikat.getBaujahr() != null){
            wpBasis.setBaujahr(wpDuplikat.getBaujahr());
        }
        if (wpBasis.getOrt() == null || wpBasis.getOrt().isEmpty()){
            wpBasis.setOrt(wpDuplikat.getOrt());
        }
        if ((wpBasis.getBetreiber() == null ||  wpBasis.getBetreiber().isEmpty()) && wpDuplikat.getBetreiber() != null){
            wpBasis.setBetreiber(wpDuplikat.getBetreiber());
        }
        if ((wpBasis.getBemerkungen() == null ||  wpBasis.getBemerkungen().isEmpty()) && wpDuplikat.getBemerkungen() != null){
            wpBasis.setBemerkungen(wpDuplikat.getBemerkungen());

        }

        addiereAnzahl(wpBasis, wpDuplikat);
        addiereLeistung(wpBasis, wpDuplikat);

        for (TurbinenGruppe gruppe : wpDuplikat.getTurbinenGruppen()){
            wpBasis.fuegeTurbinenGruppeHinzu(gruppe);
        }
    }


    private static void addiereAnzahl(WindPark wpBasis, WindPark wpDuplikat){
        Integer anzahlA =  wpBasis.getAnzahlGesamt();
        Integer anzahlB =   wpDuplikat.getAnzahlGesamt();
        if (anzahlA != null || anzahlB != null){
            int sumAnzahl = (anzahlA != null ? anzahlA : 0) + (anzahlB != null ? anzahlB : 0);
            wpBasis.setAnzahlGesamt(sumAnzahl);
        }
    }


    private static void addiereLeistung(WindPark wpBasis, WindPark wpDuplikat){
        Double leistungA = wpBasis.getGesamtleistungMW();
        Double leistungB = wpDuplikat.getGesamtleistungMW();
        if (leistungA != null || leistungB != null){
            double sumLeistung = (leistungA != null ? leistungA : 0.0) + (leistungB != null ? leistungB : 0.0);
            wpBasis.setGesamtleistungMW(sumLeistung);
        }
    }

}
