package control;

import res.*;
import util.*;
import model.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class WindparkController {


    /**
     * Liest die CSV-Datei der Windkraftanlagen ein und erstellt eine Liste von Windpark-Objekten.
     *
     * Vorbedingung: Die CSV-Datei im Pfad Konstanten.CSV_DATEI ist vorhanden.
     * Nachbedingung: Alle gültigen Zeilen sind als Windpark-Objekte in der Liste enthalten.
     *
     * @return Liste von Windpark (evtl. inklusive Duplikaten vor dem Zusammenfassen)
     * @throws IOException falls beim Dateizugriff ein Fehler auftritt
     */
    public static List<WindPark> ladeWindparks() throws IOException {
        List<WindPark> windparks = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(Konstanten.CSV_DATEI))) {

            // erste Zeiler überspringen
            String line = reader.readLine();

            if (line != null && line.startsWith("OBJECTID")) {
                line = reader.readLine();
            }

            // Zeilen einlesen

            while (line != null) {
                List<String> felder = CsvUtils.parseZeileRespektiertAnfuehrungszeichen(line);
                if (felder.isEmpty()) {
                    line = reader.readLine();
                    continue;
                }

                // Felder aufsplitten entsprechend der CSV_Struktur
                int objectId = parseIntSafe(felder, 0, -1);
                String name = getStringSafe(felder, 1);
                String baujahr = getStringSafe(felder, 2);
                Double gesamtLeistung = parseDoubleSafe(felder, 3);
                Integer anzahl = parseIntNullable(felder, 4);
                String typ = getStringSafe(felder, 5);
                String ort = getStringSafe(felder, 6);
                String landkreis = getStringSafe(felder, 7);
                Double breitengrad = parseDoubleSafe(felder, 8);
                Double laengengrad = parseDoubleSafe(felder, 9);
                String betreiber = getStringSafe(felder, 10);
                String bemerkungen = getStringSafe(felder, 11);


                // GeoPosition erstellen, falls Koordinaten vorhanden
                GeoPosition position = null;
                if (breitengrad != null && laengengrad != null) {
                    position = new GeoPosition(breitengrad, laengengrad);
                }


                // Windpark-Objekt erzeugen

                WindPark wp = new WindPark(objectId, name, baujahr,
                        gesamtLeistung, anzahl,
                        ort, landkreis, position,
                        betreiber, bemerkungen);

                // TurbineGruppe aus Typ-Feld erzeugen(falls vorhanden)
                if (typ != null && !typ.isEmpty()) {
                    TurbinenGruppe gruppe = parseTurbinenGruppe(typ, baujahr);
                    if (gruppe != null) {
                        wp.fuegeTurbinenGruppeHinzu(gruppe);
                    }
                }

                windparks.add(wp);
                line = reader.readLine();
            }
        }

//        GeoKorrekturService.korrigiereKoordinaten(windparks);
//        windparks = DoppelteWindpark.entferneRedundanteWindpark(windparks);

        return windparks;


    }





    /**
     * Hilfsmethode: Parst eine Turbinen-Gruppe aus dem Typ-String.
     *
     * Erwartete Beispiele:
     * - "Vestas V80-2.0MW (9×)"  -> typBezeichnung="Vestas V80-2.0MW", anzahl=9
     * - "Enercon E-82 (9x)"      -> typBezeichnung="Enercon E-82", anzahl=9
     * - "Enercon E-82"           -> typBezeichnung="Enercon E-82", anzahl=0
     *
     * Vorbedingung: keine (typText darf auch null/leer sein)
     * Nachbedingung:
     * - Wenn typText null/leer ist: Rückgabe null.
     * - Sonst: Rückgabe ist eine TurbinenGruppe mit
     *   - typBezeichnung = sinnvoll gekürzt (ohne "(...)" falls vorhanden)
     *   - anzahl = Zahl in der Klammer (falls parsebar), sonst 0
     *
     * @param typText der Typ-String aus der CSV
     * @param baujahr das Baujahr als String (für die Gruppe)
     * @return TurbinenGruppe-Objekt oder null bei null/leer
     */

    public static TurbinenGruppe parseTurbinenGruppe(String typText, String baujahr) throws IOException {

        if (typText == null || typText.trim().isEmpty()) {
            return null;
        }

        final String text = typText.trim();

        String typBezeichnung = text;

        int anzahl = 0;

        final int idxKlammerAuf = text.indexOf('(');

        if (idxKlammerAuf != -1) {

            // Typ = alles vor "("
            typBezeichnung = text.substring(0, idxKlammerAuf).trim();

            //Inhalt zwischen "(" und ")" holen
            final int start = idxKlammerAuf + 1;
            final int end = text.indexOf(')', start);

            if (end > start) {
                final String inKlammer = text.substring(start, end);

                // alles ausßer ziffern entfernen
                final String nurZiffern = inKlammer.replaceAll("\\D", "");

                if (!nurZiffern.isEmpty()) {
                    try {
                        anzahl = Integer.parseInt(nurZiffern);
                    }catch (NumberFormatException e) {
                        anzahl = 0;
                    }
                }
            }
        }

        return new TurbinenGruppe(typBezeichnung, anzahl, baujahr);

    }





















    // Hilfsmethoden zum sicheren Parsen verschiedener Datentypen aus String-Listen:

    private static String getStringSafe(List<String> felder, int index) {
        if (index < felder.size()) {
            String s = felder.get(index);
            return (s != null) ? s.trim() : "";
        }
        return "";
    }

    private static Integer parseIntSafe(List<String> felder, int index, int defaultWert) {
        try {
            if (index < felder.size() && !felder.get(index).isEmpty()) {
                return Integer.parseInt(felder.get(index).trim());
            }
        } catch (NumberFormatException e) {
            // ungültige Zahl
        }
        return defaultWert;
    }

    private static Integer parseIntNullable(List<String> felder, int index) {
        try {
            if (index < felder.size() && !felder.get(index).isEmpty()) {
                return Integer.parseInt(felder.get(index).trim());
            }
        } catch (NumberFormatException e) {
            // ungültige Zahl
        }
        return null;
    }

    private static Double parseDoubleSafe(List<String> felder, int index) {
        try {
            if (index < felder.size() && !felder.get(index).isEmpty()) {
                return Double.parseDouble(felder.get(index).trim());
            }
        } catch (NumberFormatException e) {
            // ungültiger Double-Wert
        }
        return null;
    }
}
