package util;

import model.GeoPosition;
import model.TurbinenGruppe;
import model.WindPark;
import res.Konstanten;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Service-Klasse zum Entfernen doppelter Windparks aus einer Liste.
 * <p>
 * Zwei Windparks gelten hier als Duplikat, wenn:
 * - ihr Name identisch ist und
 * - ihre Entfernung kleiner als {Konstanten#STANDARD_EPSILON_KM} ist.
 */
public class DoppelteWindpark {

    /**
     * Privater Konstruktor, da es sich um eine Utility-Klasse handelt.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Es kann kein Objekt dieser Klasse erzeugt werden.
     */
    private DoppelteWindpark() {
        // absichtlich leer
    }

    /**
     * Entfernt redundante Einträge (Duplikate) aus einer Windpark-Liste.
     * Wenn zwei Parks als identisch gelten, werden ihre Daten in einem Park zusammengeführt.
     * <p>
     * Vorbedingung:
     * - liste != null
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     * - Pro Standort (Name + Koordinate) existiert höchstens ein Windpark.
     *
     * @param liste Liste der Windparks (kann Duplikate enthalten)
     * @return neue Liste ohne redundante Windparks
     */
    public static List<WindPark> entferneRedundanteWindpark(List<WindPark> liste) {


        List<WindPark> result = new ArrayList<>(liste);
        float eps = Konstanten.STANDARD_EPSILON_KM;

        for (int i = Konstanten.INDEX_START; i < result.size(); i += Konstanten.INDEX_OFFSET_NAECHSTES) {
            WindPark wpA = result.get(i);
            if (wpA == null) {
                continue;
            }

            String nameA = wpA.getName();
            GeoPosition posA = wpA.getGeoPosition();
            if (posA == null) {
                continue;
            }

            int j = i + Konstanten.INDEX_OFFSET_NAECHSTES;
            while (j < result.size()) {
                WindPark wpB = result.get(j);
                if (wpB == null) {
                    j += Konstanten.INDEX_OFFSET_NAECHSTES;
                    continue;
                }

                String nameB = wpB.getName();
                GeoPosition posB = wpB.getGeoPosition();
                if (posB == null) {
                    j += Konstanten.INDEX_OFFSET_NAECHSTES;
                    continue;
                }

                float dist = Graph.berechneDistanzKm(
                        posA.getBreitengrad(), posA.getLaengengrad(),
                        posB.getBreitengrad(), posB.getLaengengrad());

                if (dist < eps && Objects.equals(nameA, nameB)) {
                    kombiniereWindparks(wpA, wpB);
                    result.remove(j);
                } else {
                    j += Konstanten.INDEX_OFFSET_NAECHSTES;
                }
            }
        }

        return result;
    }

    /**
     * Kombiniert die Daten von zwei redundanten Windparks (wpBasis und wpDuplikat).
     * Die Gruppen, Leistung und Anzahl von wpDuplikat werden in wpBasis eingearbeitet.
     * <p>
     * Vorbedingung:
     * - wpBasis != null
     * - wpDuplikat != null
     * <p>
     * Nachbedingung:
     * - wpBasis enthält die vereinigten Daten beider Windparks.
     *
     * @param wpBasis    der zu behaltende Windpark
     * @param wpDuplikat der zu entfernende Windpark, dessen Daten übernommen werden
     */
    public static void kombiniereWindparks(WindPark wpBasis, WindPark wpDuplikat) {


        if (istLeer(wpBasis.getBaujahr()) && !istLeer(wpDuplikat.getBaujahr())) {
            wpBasis.setBaujahr(wpDuplikat.getBaujahr());
        }
        if (istLeer(wpBasis.getOrt()) && !istLeer(wpDuplikat.getOrt())) {
            wpBasis.setOrt(wpDuplikat.getOrt());
        }


        addiereAnzahl(wpBasis, wpDuplikat);
        addiereLeistung(wpBasis, wpDuplikat);

        for (TurbinenGruppe gruppe : wpDuplikat.getTurbinenGruppen()) {
            if (gruppe != null) {
                wpBasis.fuegeTurbinenGruppeHinzu(gruppe);
            }
        }
    }

    /**
     * Addiert (falls vorhanden) die Gesamtanzahl beider Windparks.
     * <p>
     * Vorbedingung:
     * - wpBasis != null
     * - wpDuplikat != null
     * <p>
     * Nachbedingung:
     * - wpBasis enthält die Summenanzahl, falls mindestens eine Seite eine Anzahl besitzt.
     */
    private static void addiereAnzahl(WindPark wpBasis, WindPark wpDuplikat) {


        Integer anzahlA = wpBasis.getAnzahlGesamt();
        Integer anzahlB = wpDuplikat.getAnzahlGesamt();

        if (anzahlA != null || anzahlB != null) {
            int sumAnzahl = (anzahlA != null ? anzahlA : Konstanten.MIN_ANZAHL)
                    + (anzahlB != null ? anzahlB : Konstanten.MIN_ANZAHL);
            wpBasis.setAnzahlGesamt(sumAnzahl);
        }
    }

    /**
     * Addiert (falls vorhanden) die Gesamtleistung beider Windparks.
     * <p>
     * Vorbedingung:
     * - wpBasis != null
     * - wpDuplikat != null
     * <p>
     * Nachbedingung:
     * - wpBasis enthält die Summenleistung, falls mindestens eine Seite eine Leistung besitzt.
     */
    private static void addiereLeistung(WindPark wpBasis, WindPark wpDuplikat) {

        Float leistungA = wpBasis.getGesamtleistungMW();
        Float leistungB = wpDuplikat.getGesamtleistungMW();

        if (leistungA != null || leistungB != null) {
            float sumLeistung = (leistungA != null ? leistungA : Konstanten.MIN_LEISTUNG_MW)
                    + (leistungB != null ? leistungB : Konstanten.MIN_LEISTUNG_MW);
            wpBasis.setGesamtleistungMW(sumLeistung);
        }
    }

    /**
     * Prüft, ob ein Text null oder leer (nach trim) ist.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe ist true genau dann, wenn text == null oder text.trim().isEmpty().
     *
     * @param text Text
     * @return true, wenn text leer ist
     */
    private static boolean istLeer(String text) {
        return text == null || text.trim().isEmpty();
    }
}
