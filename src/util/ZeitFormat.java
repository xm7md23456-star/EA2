package util;

import res.Konstanten;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Hilfsklasse zur Formatierung von Zeiten.
 * <p>
 * Anforderung aus der Nutzer-Rückmeldung:
 * - Keine Minuten ausgeben, sondern nur Stunden.
 * <p>
 * Umsetzung:
 * - Zeiten werden intern als double in Stunden geführt.
 * - Für die Ausgabe werden sie auf 1 Nachkommastelle gerundet und ohne ".0" ausgegeben.
 */
public class ZeitFormat {

    private ZeitFormat() {
        // Utility-Klasse: keine Instanzen
    }

    /**
     * Formatiert eine Uhrzeit als Stundenwert ohne Minuten.
     * <p>
     * Vorbedingung:
     * - stunden >= 0
     * <p>
     * Nachbedingung:
     * - Rückgabe enthält nur Stunden (ggf. mit einer Nachkommastelle).
     *
     * @param stunden Uhrzeit in Stunden
     * @return formatierter String
     */
    public static String formatUhr(float stunden) {


        BigDecimal bd = BigDecimal
                .valueOf(stunden)
                .setScale(Konstanten.SKALA_EINE_NACHKOMMA, RoundingMode.HALF_UP);

        return bd.stripTrailingZeros().toPlainString();
    }

    /**
     * Formatiert eine Dauer (Stunden) für die Ausgabe.
     * <p>
     * Vorbedingung:
     * - stunden >= 0
     * <p>
     * Nachbedingung:
     * - Rückgabe ist ein Stundenwert ohne Minuten.
     *
     * @param stunden Dauer in Stunden
     * @return String
     */
    public static String formatDauer(float stunden) {
        return formatUhr(stunden);
    }
}
