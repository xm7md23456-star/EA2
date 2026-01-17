package util;

import model.TurbinenGruppe;
import model.WindPark;
import res.Konstanten;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

/**
 * Hilfsklasse zum Ermitteln und Prüfen des Herstellers anhand der Typbezeichnung.
 * <p>
 * Hintergrund:
 * - In der CSV existiert kein explizites Hersteller-Feld.
 * - Der Hersteller steckt i.d.R. am Anfang der Typbezeichnung (z.B. "Enercon E-82").
 * - Wir leiten daher den Hersteller heuristisch aus dem ersten Token ab.
 */
public class HerstellerService {

    private HerstellerService() {
        // Utility-Klasse: keine Instanzen
    }

    /**
     * Bestimmt den Hersteller eines Windparks.
     * <p>
     * Vorbedingung:
     * - park != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist null, falls keine Typbezeichnung vorhanden ist.
     * - Sonst Rückgabe ist das erste Wort der Typbezeichnung (getrimmt).
     *
     * @param park Windpark
     * @return Herstellername oder null
     */

    public static String bestimmeHersteller(WindPark park) {


        Set<String> alle = bestimmeAlleHersteller(park);
        if (alle.isEmpty()) {
            return null;
        }

        return alle.iterator().next();
    }

    public static Set<String> bestimmeAlleHersteller(WindPark park) {
        ;

        Set<String> hersteller = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

        for (TurbinenGruppe g : park.getTurbinenGruppen()) {
            if (g == null) {
                continue;
            }

            String h = extrahiereHerstellerAusTyp(g.getTypBezeichnung());
            if (h != null) {
                hersteller.add(h);
            }
        }



        return hersteller;
    }

    private static String extrahiereHerstellerAusTyp(String typText) {
        if (typText == null) {
            return null;
        }

        String trimmed = typText.trim();
        if (trimmed.isEmpty()) {
            return null;
        }

        int idx = trimmed.indexOf(Konstanten.ZEICHEN_SPACE);
        if (idx == Konstanten.INDEX_NICHT_GEFUNDEN) {
            return trimmed;
        }

        String hersteller = trimmed.substring(Konstanten.INDEX_START, idx).trim();
        return hersteller.isEmpty() ? null : hersteller;
    }
    /**
     * Prüft, ob der Park irgendwo (in irgendeiner TurbinenGruppe) den Hersteller enthält.
     * <p>
     * Vorbedingung:
     * - park != null
     * - herstellerTeil != null
     * <p>
     * Nachbedingung:
     * - true, wenn irgendeine Typbezeichnung den Teilstring enthält (case-insensitive).
     *
     * @param park Windpark
     * @param herstellerTeil Eingabe (Teilstring)
     * @return true, wenn der Hersteller im Park vorkommt
     */
    public static boolean enthaeltHersteller(WindPark park, String herstellerTeil) {
        ;

        String gesucht = herstellerTeil.trim().toLowerCase(Locale.ROOT);
        if (gesucht.isEmpty()) {
            return false;
        }

        for (TurbinenGruppe g : park.getTurbinenGruppen()) {
            if (g == null) {
                continue;
            }

            String typ = g.getTypBezeichnung();
            if (typ == null) {
                continue;
            }

            if (typ.toLowerCase(Locale.ROOT).contains(gesucht)) {
                return true;
            }
        }

        return false;
    }
}
