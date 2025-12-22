package util;

import res.*;
import java.util.ArrayList;
import java.util.List;


/**
 * Diese Klasse enthaelt Hilfsmethoden fuer den Umgang mit CSV-Daten.
 *
 * Wichtig:
 *  - parseZeileRespektiertAnfuehrungszeichen trennt an Kommas,
 *    ABER ignoriert Kommas innerhalb von Anfuehrungszeichen.
 */

public class CsvUtils implements Konstanten {


    private CsvUtils() {
        // Utility-Klasse, keine Objekte notwendig.
    }

    /**
     * Parst eine CSV-Zeile in einzelne Felder.
     *
     * Vorbedingung:
     * - zeile != null
     *
     * Nachbedingung:
     * - Rueckgabe-Liste enthaelt mind. 1 Eintrag (kann leerer String sein)
     */
    public static List<String> parseZeileRespektiertAnfuehrungszeichen(String zeile) {
        List<String> felder = new ArrayList<>();
        if (zeile == null || zeile.isEmpty()) {
            felder.add("");
            return felder;
        }

        StringBuilder aktuellesFeld = new StringBuilder();
        boolean inQuotes = false;
        boolean inKlammern = false;

        for (int i = 0; i < zeile.length(); i++) {
            char c = zeile.charAt(i);

            if (c == CSV_TEXT_BEGRENZER ) {
                // Wechsel innerhalb / ausserhalb von Anführungszeichen
                inQuotes = !inQuotes;


            }
            if (c == CSV_TEXT_BEGR_BEGNNN) {
                inKlammern = true;
            }
            if (c == CSV_TEXT_BEGR_ENDE) {
                inKlammern = false;
            }
            else if (c == CSV_TRENNZEICHEN.charAt(0) && !inQuotes && !inKlammern) {
                // Komma ausserhalb von Anführungszeichen -> Feldende
                felder.add(aktuellesFeld.toString().trim());
                aktuellesFeld.setLength(0);
            } else {
                aktuellesFeld.append(c);
            }
        }
        // Letztes Feld noch hinzufügen
        felder.add(aktuellesFeld.toString().trim());


        // überflüssige trailing-Leerfelder entfernen (am Ende sind viele leere Spalten)
        int letzterNichtLeer = felder.size() - 1;
        while (letzterNichtLeer >= 0 && felder.get(letzterNichtLeer).isEmpty()) {
            letzterNichtLeer--;
        }


        return new ArrayList<>(felder.subList(0,letzterNichtLeer + 1));
    }
}
