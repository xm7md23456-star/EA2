package control;

import model.GeoPosition;
import model.TurbinenGruppe;
import model.WindPark;
import res.Konstanten;
import res.TextKonstanten;
import util.CsvUtils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller zum Einlesen der CSV-Datei und zum Erzeugen von {WindPark}-Objekten.
 * <p>
 * Aufgabe:
 * - Datei zeilenweise lesen
 * - CSV-Zeilen in Felder zerlegen
 * - Objekte erstellen
 * <p>
 */
public class WindparkController implements TextKonstanten {

    /**
     * Liest die CSV-Datei der Windkraftanlagen ein und erstellt eine Liste von {WindPark}-Objekten.
     * <p>
     * Vorbedingung:
     * - Die Datei existiert und ist lesbar.
     * <p>
     * Nachbedingung:
     * - Rückgabe ist nicht null.
     * - Jede eingelesene (nicht-leere) Datenzeile wurde als {WindPark} in die Liste übernommen.
     *
     * @return Liste der eingelesenen Windparks
     * @throws IOException falls beim Dateizugriff ein Fehler auftritt
     */
    public List<WindPark> ladeWindparks() throws IOException {
        List<WindPark> windparks = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(Konstanten.CSV_DATEI))) {

            String line = reader.readLine();

            // Header überspringen (falls vorhanden)
            if (line != null && line.startsWith(Konstanten.CSV_HEADER_OBJECTID)) {
                line = reader.readLine();
            }

            while (line != null) {
                List<String> felder = CsvUtils.parseZeileRespektiertAnfuehrungszeichen(line);

                if (felder.isEmpty()) {
                    line = reader.readLine();
                    continue;
                }

                WindPark wp = erstelleWindparkAusFeldern(felder);
                windparks.add(wp);

                line = reader.readLine();
            }
        }

        return windparks;
    }

    /**
     * Erstellt ein WindPark Objekt aus einer Liste bereits geparster CSV-Felder.
     * <p>
     * Vorbedingung:
     * - felder != null
     * <p>
     * Nachbedingung:
     * - Rückgabe != null
     *
     * @param felder CSV-Felder einer Datenzeile
     * @return erzeugter WindPark
     */
    private WindPark erstelleWindparkAusFeldern(List<String> felder) {


        int objectId = leseIntMitDefault(felder, Konstanten.CSV_COL_OBJECTID, Konstanten.DEFAULT_OBJECT_ID);
        String name = leseString(felder, Konstanten.CSV_COL_NAME);
        String baujahr = leseString(felder, Konstanten.CSV_COL_BAUJAHR);
        Float gesamtLeistung = leseFloatNullable(felder, Konstanten.CSV_COL_GESAMTLEISTUNG);
        Integer anzahl = leseIntNullable(felder, Konstanten.CSV_COL_ANZAHL);
        String typ = leseString(felder, Konstanten.CSV_COL_TYP);
        String ort = leseString(felder, Konstanten.CSV_COL_ORT);
        String landkreis = leseString(felder, Konstanten.CSV_COL_LANDKREIS);
        Float breitengrad = leseFloatNullable(felder, Konstanten.CSV_COL_BREITENGRAD);
        Float laengengrad = leseFloatNullable(felder, Konstanten.CSV_COL_LAENGENGRAD);
        String betreiber = leseString(felder, Konstanten.CSV_COL_BETREIBER);
        String bemerkungen = leseString(felder, Konstanten.CSV_COL_BEMERKUNGEN);

        GeoPosition position = erstelleGeoPositionFallsMoeglich(breitengrad, laengengrad);

        WindPark wp = new WindPark(
                objectId,
                name,
                baujahr,
                gesamtLeistung,
                anzahl,
                ort,
                landkreis,
                position,
                betreiber,
                bemerkungen
        );

        TurbinenGruppe gruppe = parseTurbinenGruppe(typ, baujahr);
        if (gruppe != null) {
            wp.fuegeTurbinenGruppeHinzu(gruppe);
        }

        return wp;
    }

    /**
     * Erstellt eine {GeoPosition}, falls beide Koordinaten vorhanden sind.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe ist null genau dann, wenn mind. eine Koordinate null ist.
     *
     * @param breitengrad Breitengrad oder null
     * @param laengengrad Längengrad oder null
     * @return GeoPosition oder null
     */
    private GeoPosition erstelleGeoPositionFallsMoeglich(Float breitengrad, Float laengengrad) {
        if (breitengrad == null || laengengrad == null) {
            return null;
        }
        return new GeoPosition(breitengrad, laengengrad);
    }

    /**
     * Parst eine TurbinenGruppe aus einem Typ-String.
     * <p>
     * Beispiele (nur zur Erklärung):
     * - "Enercon E-82 (9x)" → Typ "Enercon E-82" und Anzahl 9
     * - "Enercon E-82" → Typ "Enercon E-82" und Anzahl 0
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe ist null, wenn typText null/leer ist.
     * - Sonst: Rückgabe != null.
     *
     * @param typText Typtext aus der CSV
     * @param baujahr Baujahr (wird in die Gruppe übernommen)
     * @return TurbinenGruppe oder null
     */
    private TurbinenGruppe parseTurbinenGruppe(String typText, String baujahr) {
        if (typText == null) {
            return null;
        }

        String text = typText.trim();
        if (text.isEmpty()) {
            return null;
        }

        String typBezeichnung = text;
        int anzahl = Konstanten.MIN_ANZAHL;

        int idxKlammerAuf = text.indexOf(Konstanten.ZEICHEN_KLAMMER_AUF);
        if (idxKlammerAuf != Konstanten.INDEX_NICHT_GEFUNDEN) {

            // Typ = alles vor "("
            typBezeichnung = text.substring(Konstanten.INDEX_START, idxKlammerAuf).trim();

            // Inhalt zwischen "(" und ")" holen
            int start = idxKlammerAuf + Konstanten.INDEX_OFFSET_NAECHSTES;
            int end = text.indexOf(Konstanten.ZEICHEN_KLAMMER_ZU, start);

            if (end > start) {
                String inKlammer = text.substring(start, end);
                String nurZiffern = inKlammer.replaceAll(Konstanten.REGEX_NICHT_ZIFFER, TXT_LEER);

                Integer parsed = parseIntNullable(nurZiffern);
                if (parsed != null) {
                    anzahl = parsed;
                }
            }
        }

        return new TurbinenGruppe(typBezeichnung, anzahl, baujahr);
    }

    /**
     * Liest ein String-Feld sicher aus einer Feldliste.
     * <p>
     * Vorbedingung:
     * - felder != null
     * - index >= 0
     * <p>
     * Nachbedingung:
     * - Rückgabe != null (leer, wenn Feld fehlt).
     *
     * @param felder Feldliste
     * @param index Index
     * @return getrimmter String oder leer
     */
    private String leseString(List<String> felder, int index) {

        if (index < felder.size()) {
            String s = felder.get(index);
            return (s == null) ? TXT_LEER : s.trim();
        }

        return TXT_LEER;
    }

    /**
     * Liest ein Integer-Feld sicher aus einer Feldliste.
     * <p>
     * Vorbedingung:
     * - felder != null
     * - index >= 0
     * <p>
     * Nachbedingung:
     * - Rückgabe ist null oder ein Integer.
     *
     * @param felder Feldliste
     * @param index Index
     * @return Integer oder null
     */
    private Integer leseIntNullable(List<String> felder, int index) {


        if (index >= felder.size()) {
            return null;
        }

        String raw = felder.get(index);
        if (raw == null) {
            return null;
        }

        String text = raw.trim();
        if (text.isEmpty()) {
            return null;
        }

        return parseIntNullable(text);
    }

    /**
     * Liest ein Integer-Feld; bei Fehlern wird ein Default-Wert geliefert.
     * <p>
     * Vorbedingung:
     * - felder != null
     * - index >= 0
     * <p>
     * Nachbedingung:
     * - Rückgabe ist ein Integer (nie null).
     *
     * @param felder Feldliste
     * @param index Index
     * @param defaultWert Default
     * @return Integerwert oder default
     */
    private int leseIntMitDefault(List<String> felder, int index, int defaultWert) {
        Integer wert = leseIntNullable(felder, index);
        return (wert == null) ? defaultWert : wert;
    }

    /**
     * Liest ein Float-Feld sicher aus einer Feldliste.
     * <p>
     * Vorbedingung:
     * - felder != null
     * - index >= 0
     * <p>
     * Nachbedingung:
     * - Rückgabe ist null oder ein Float.
     *
     * @param felder Feldliste
     * @param index Index
     * @return Float oder null
     */
    private Float leseFloatNullable(List<String> felder, int index) {


        if (index >= felder.size()) {
            return null;
        }

        String raw = felder.get(index);
        if (raw == null) {
            return null;
        }

        String text = raw.trim();
        if (text.isEmpty()) {
            return null;
        }

        try {
            return Float.parseFloat(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Parst einen Integer aus einem Text oder liefert null.
     * <p>
     * Vorbedingung:
     * - text != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist null oder ein Integer.
     *
     * @param text Text
     * @return Integer oder null
     */
    private Integer parseIntNullable(String text) {

        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
