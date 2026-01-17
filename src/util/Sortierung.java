package util;

import java.util.ArrayList;
import java.util.List;
import model.WindPark;
import res.Konstanten;

/**
 * Sortieralgorithmus: Insertion Sort.
 * <p>
 * Idee:
 * - Der linke Teil der Liste (Index 0 bis i-1) wird als "bereits sortiert" betrachtet.
 * - Das Element an Position i (key) wird in diesen sortierten Teil an der richtigen Stelle eingefügt.
 * - Dazu werden alle Elemente, die größer als key sind, um eine Position nach rechts verschoben.
 * - Danach wird key in die freigewordene Position gesetzt.
 * <p>
 * - Laufzeit: Best Case O(n) (fast sortiert), Worst Case O(n^2).
 */
public class Sortierung {


    /**
     * Sortiert eine Liste von WindParks nach "Anzahl Windräder" (absteigend, nulls last) und danach nach "Name"
     * (alphabetisch, ignoreCase, nulls last) mittels Insertion Sort.
     * <p>
     * Vorbedingung:
     * - list != null
     * <p>
     * Nachbedingung:
     * - list ist gemäß Vergleichsregel sortiert
     * - list enthält genau dieselben Elemente wie vorher (nur Reihenfolge geändert)
     * - relative Reihenfolge von "gleich bewerteten" Elementen bleibt erhalten (stabil)
     *
     * @param parks Eingabeliste
     */
    public static List<WindPark> sortiereNachAnzahlDannName(List<WindPark> parks) {
        List<WindPark> kopie = new ArrayList<>(parks); // Kopie erstellen, damit die Originaldaten unveraendert bleiben
        insertionSortAnzahlDannName(kopie);
        return kopie;
    }



    /**
     * Sortiert eine Liste von WindParks nach "Gesamtleistung" absteigend (nulls last) mittels Insertion Sort.
     * <p>
     * Vorbedingung:
     * - list != null
     * <p>
     * Nachbedingung:
     * - list ist nach Leistung absteigend sortiert
     * - null-Leistungen stehen am Ende
     * - list enthält genau dieselben Elemente wie vorher (nur Reihenfolge geändert)
     *
     * @param parks Liste
     */
    public static List<WindPark> sortiereNachLeistung(List<WindPark> parks) {
        List<WindPark> kopie = new ArrayList<>(parks); // Kopie erstellen, damit die Originaldaten unveraendert bleiben
        insertionSortLeistungAbsteigend(kopie);
        return kopie;
    }


    /**
     * Insertion Sort (stabil) für die Regel: Anzahl Windräder absteigend, dann Name aufsteigend.
     * <p>
     * Vorbedingung:
     * - list != null
     * <p>
     * Nachbedingung:
     * - list ist gemäß compareAnzahlAbsteigendDannName(...) sortiert
     * - list enthält dieselben Elemente wie vorher
     *
     * @param list Liste
     */
    private static void insertionSortAnzahlDannName(List<WindPark> list) {
        for (int i = Konstanten.INDEX_OFFSET_NAECHSTES; i < list.size(); i += Konstanten.INDEX_OFFSET_NAECHSTES) { // starte bei 1, weil Index 0 alleine schon sortiert ist
            WindPark key = list.get(i); // Element merken, das an die richtige Position eingefuegt wird
            int j = i - Konstanten.INDEX_OFFSET_NAECHSTES; // linken Nachbarindex setzen, um nach links zu schieben

            while (j >= Konstanten.INDEX_START && compareAnzahlDannName(list.get(j), key) > Konstanten.INDEX_START) { // solange linkes Element größer ist, wird geschoben
                list.set(j + Konstanten.INDEX_OFFSET_NAECHSTES, list.get(j)); // linkes Element nach rechts verschieben
                j -= Konstanten.INDEX_OFFSET_NAECHSTES; // einen Schritt nach links gehen
            }

            list.set(j + Konstanten.INDEX_OFFSET_NAECHSTES, key); // key an die gefundene Einfuegeposition setzen
        }
    }


    /**
     * Vergleichsfunktion für die Sortierung "Anzahl Windräder dann Name".
     * <p>
     * Vergleichsregel:
     * 1) Anzahl Windräder aufsteigend (kleiner zuerst), nulls last
     * 2) Wenn Anzahl gleich ist: Name alphabetisch (ignoreCase), nulls last
     * <p>
     * Vorbedingung:
     * - keine (a oder b dürfen null sein)
     * <p>
     * Nachbedingung:
     * - Ergebnis < 0: a kommt vor b
     * - Ergebnis = 0: a und b gelten als gleich nach Kriterien
     * - Ergebnis > 0: a kommt nach b
     *
     * @param a erstes Objekt
     * @param b zweites Objekt
     * @return Vergleichsergebnis gemäß Comparator-Konvention
     */
    private static int compareAnzahlDannName(WindPark a, WindPark b) {
        Integer anzahlA = (a == null) ? null : a.getAnzahlGesamt();
        Integer anzahlB = (b == null) ? null : b.getAnzahlGesamt();

        int anzahlCmp = compareIntegerNullLast(anzahlA, anzahlB); // Anzahl vergleichen, nulls sollen dabei "nach hinten"
        if (anzahlCmp != Konstanten.INDEX_START) {
            return anzahlCmp;
        }

        String nameA = (a == null) ? null : a.getName();
        String nameB = (b == null) ? null : b.getName();

        return compareStringNullLastIgnoreCase(nameA, nameB); // bei gleicher Anzahl nach Name sortieren
    }


    /**
     * Hilfsvergleich für Integer: absteigend, nulls last.
     * <p>
     * Vorbedingung:
     * - keine (a oder b dürfen null sein)
     * <p>
     * Nachbedingung:
     * - null wird als "größer" behandelt, damit null-Werte am Ende stehen
     * - ansonsten absteigender Zahlenvergleich (größere Zahl zuerst)
     *
     * @param a erste Zahl (darf null sein)
     * @param b zweite Zahl (darf null sein)
     * @return Vergleichsergebnis gemäß Comparator-Konvention
     */
    private static int compareIntegerNullLast(Integer a, Integer b) {
        if (a == null && b == null) { // beide fehlen -> gleich
            return Konstanten.INDEX_START; // gleich
        }
        if (a == null) { // a fehlt -> soll nach hinten
            return Konstanten.INDEX_OFFSET_NAECHSTES; // +1: a ist "größer"
        }
        if (b == null) { // b fehlt -> soll nach hinten
            return Konstanten.INDEX_NICHT_GEFUNDEN; // -1: a ist "kleiner"
        }
        return Integer.compare(b.intValue(), a.intValue());
    }


    /**
     * Hilfsvergleich für Strings mit "nulls last" und ignoreCase.
     * <p>
     * Vorbedingung:
     * - keine (a oder b dürfen null sein)
     * <p>
     * Nachbedingung:
     * - null wird als "größer" behandelt, damit null-Strings am Ende stehen
     * - ansonsten alphabetischer Vergleich ohne Beachtung von Groß-/Kleinschreibung
     *
     * @param a erster String (darf null sein)
     * @param b zweiter String (darf null sein)
     * @return Vergleichsergebnis gemäß Comparator-Konvention
     */
    private static int compareStringNullLastIgnoreCase(String a, String b) {
        if (a == null && b == null) { // beide fehlen -> gleich
            return Konstanten.INDEX_START; // gleich
        }
        if (a == null) { // a fehlt -> soll nach hinten
            return Konstanten.INDEX_OFFSET_NAECHSTES; // +1: a ist "groesser"
        }
        if (b == null) { // b fehlt -> soll nach hinten
            return Konstanten.INDEX_NICHT_GEFUNDEN; // -1: a ist "kleiner"
        }
        return a.compareToIgnoreCase(b);
    }

    /**
     * Insertion Sort (stabil) für die Regel: Leistung absteigend (nulls last).
     * <p>
     * Vorbedingung:
     * - list != null
     * <p>
     * Nachbedingung:
     * - list ist gemäß compareLeistungAbsteigend(...) sortiert
     * - list enthält dieselben Elemente wie vorher
     *
     * @param list Liste, die in-place sortiert wird
     */
    private static void insertionSortLeistungAbsteigend(List<WindPark> list) { // Insertion Sort (stabil) fuer Leistung DESC
        for (int i = Konstanten.INDEX_OFFSET_NAECHSTES; i < list.size(); i += Konstanten.INDEX_OFFSET_NAECHSTES) { // starte bei 1, weil Index 0 alleine schon "sortiert" ist
            WindPark key = list.get(i); // Element merken, das an die richtige Position eingefuegt wird
            int j = i - Konstanten.INDEX_OFFSET_NAECHSTES; // linken Nachbarindex setzen, um nach links zu schieben

            while (j >= Konstanten.INDEX_START && compareLeistungAbsteigend(list.get(j), key) > Konstanten.INDEX_START) { // solange linkes Element "schlechter" ist, wird geschoben
                list.set(j + Konstanten.INDEX_OFFSET_NAECHSTES, list.get(j)); // linkes Element nach rechts verschieben
                j -= Konstanten.INDEX_OFFSET_NAECHSTES; // einen Schritt nach links gehen
            }

            list.set(j + Konstanten.INDEX_OFFSET_NAECHSTES, key); // key an die gefundene Einfuegeposition setzen
        }
    }



    /**
     * Vergleichsfunktion für die Sortierung "Leistung absteigend".
     * <p>
     * Vergleichsregel:
     * - Höhere Leistung kommt zuerst, nulls last
     * <p>
     * Vorbedingung:
     * - keine (a oder b dürfen null sein)
     * <p>
     * Nachbedingung:
     * - Ergebnis < 0: a kommt vor b (a hat mehr Leistung)
     * - Ergebnis = 0: gleich nach Kriterien
     * - Ergebnis > 0: a kommt nach b
     *
     * @param a erstes Objekt (darf null sein)
     * @param b zweites Objekt (darf null sein)
     * @return Vergleichsergebnis gemäß Comparator-Konvention
     */
    private static int compareLeistungAbsteigend(WindPark a, WindPark b) {
        Float la = (a == null) ? null : a.getGesamtleistungMW();
        Float lb = (b == null) ? null : b.getGesamtleistungMW();

        if (la == null && lb == null) { // beide Leistungen fehlen -> gleich
            return Konstanten.INDEX_START; // gleich
        }
        if (la == null) { // a ohne Leistung -> soll nach hinten
            return Konstanten.INDEX_OFFSET_NAECHSTES; // +1: a ist "größer"
        }
        if (lb == null) { // b ohne Leistung -> soll nach hinten
            return Konstanten.INDEX_NICHT_GEFUNDEN; // -1: a ist "kleiner"
        }

        return Float.compare(lb, la);
    }
}
