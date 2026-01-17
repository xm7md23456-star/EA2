package util;

import res.Konstanten;
import res.TextKonstanten;

import java.util.ArrayList;
import java.util.List;

/**
 * Hilfsklasse für den Umgang mit CSV-Zeilen.
 * <p>
 * Eigenschaften des Parsers:
 * - Trennung erfolgt am CSV-Trennzeichen.
 * - Trennzeichen innerhalb von Anführungszeichen werden ignoriert.
 * - Trennzeichen innerhalb von runden Klammern werden ebenfalls ignoriert.
 */
public class CsvUtils {

    private CsvUtils() {
        // Utility-Klasse: keine Instanzen
    }

    /**
     * Parst eine CSV-Zeile in einzelne Felder.
     * <p>
     * Vorbedingung:
     * - keine (zeile darf null sein)
     * <p>
     * Nachbedingung:
     * - Rückgabe ist nicht null.
     * - Rückgabe enthält mindestens ein Element.
     *
     * @param zeile CSV-Zeile (kann null sein)
     * @return Liste der Felder (getrimmt)
     */
    public static List<String> parseZeileRespektiertAnfuehrungszeichen(String zeile) {
        List<String> felder = new ArrayList<>();

        if (zeile == null || zeile.isEmpty()) {
            felder.add(TextKonstanten.TXT_LEER);
            return felder;
        }

        StringBuilder aktuellesFeld = new StringBuilder();

        boolean inAnfuehrungszeichen = false;
        boolean inKlammern = false;

        for (int i = Konstanten.INDEX_START; i < zeile.length(); i += Konstanten.INDEX_OFFSET_NAECHSTES) {
            char c = zeile.charAt(i);

            // Quotes behandeln: Toggle, aber Quote-Zeichen nicht übernehmen.
            if (c == Konstanten.CSV_TEXT_BEGRENZER) {

                // CSV-Escape "" -> ein "
                boolean istEscape = inAnfuehrungszeichen
                        && i + Konstanten.INDEX_OFFSET_NAECHSTES < zeile.length()
                        && zeile.charAt(i + Konstanten.INDEX_OFFSET_NAECHSTES) == Konstanten.CSV_TEXT_BEGRENZER;

                if (istEscape) {
                    aktuellesFeld.append(Konstanten.CSV_TEXT_BEGRENZER);
                    i += Konstanten.INDEX_OFFSET_NAECHSTES; // zweites " überspringen
                } else {
                    inAnfuehrungszeichen = !inAnfuehrungszeichen;
                }
                continue;
            }

            // Klammern nur außerhalb von Quotes tracken, Zeichen aber IMMER übernehmen.
            if (!inAnfuehrungszeichen) {
                if (c == Konstanten.ZEICHEN_KLAMMER_AUF) {
                    inKlammern = true;
                } else if (c == Konstanten.ZEICHEN_KLAMMER_ZU) {
                    inKlammern = false;
                }
            }

            // Trennen nur außerhalb von Quotes und Klammern.
            if (c == Konstanten.CSV_TRENNZEICHEN_CHAR && !inAnfuehrungszeichen && !inKlammern) {
                felder.add(aktuellesFeld.toString().trim());
                aktuellesFeld.setLength(Konstanten.INDEX_START);
            } else {
                aktuellesFeld.append(c);
            }
        }

        felder.add(aktuellesFeld.toString().trim());

        // Überflüssige trailing-Leerfelder entfernen (am Ende sind oft leere Spalten).
        int letzterNichtLeer = felder.size() - Konstanten.INDEX_OFFSET_NAECHSTES;
        while (letzterNichtLeer >= Konstanten.INDEX_START && felder.get(letzterNichtLeer).isEmpty()) {
            letzterNichtLeer -= Konstanten.INDEX_OFFSET_NAECHSTES;
        }

        return new ArrayList<>(
                felder.subList(Konstanten.INDEX_START, letzterNichtLeer + Konstanten.INDEX_OFFSET_NAECHSTES)
        );
    }
}
