package res;

/**
 * Enthält alle nicht-textuellen Konstanten des Programms.
 * <p>
 * Motivation:
 * - Im restlichen Code sollen keine "magischen" Zahlen/Zeichen stehen.
 * - Änderungen werden zentral an einer Stelle vorgenommen.
 * <p>
 * Vorbedingung: -
 * Nachbedingung: -
 */
public interface Konstanten {

    /* ============================================================================
     * Allgemeine Hilfswerte
     * ============================================================================ */

    /** Startindex (0-basiert) für Schleifen/Listen. */
    int INDEX_START = 0;

    /** Offset für "nächster Index" (z.B. i + 1). */
    int INDEX_OFFSET_NAECHSTES = 1;

    /** "Nicht gefunden"-Marker (z.B. indexOf liefert -1). */
    int INDEX_NICHT_GEFUNDEN = -1;

    /** Minimaler int-Wert für "Anzahl"-artige Größen. */
    int MIN_ANZAHL = 0;

    /** Kleinste erlaubte Tagnummer (Tag 1, Tag 2, ...). */
    int MIN_TAG_NR = 1;

    /** Minimale Zeit in Millisekunden. */
    long MIN_ZEIT_MS = 0L;

    /** Kleinstmögliche Zeit-/Dauerangabe (in Stunden). */
    float MIN_STUNDEN = 0.0f;

    /** Kleinstmögliche Leistung (in MW). */
    float MIN_LEISTUNG_MW = 0.0f;

    /** Konstante für 1.0 (für Formeln ohne "magische" Literale). */
    float EINS_FLOAT = 1.0f;

    /** Konstante für 2.0 (z.B. Haversine-Halbierung). */
    float ZWEI_FLOAT = 2.0f;

    /** Anzahl Beispiele, die wir in der Konsole ausgeben. */
    int BEISPIEL_ANZAHL = 5;

    /** Skala für Zeitformatierung (1 Nachkommastelle). */
    int SKALA_EINE_NACHKOMMA = 1;

    /** Standardwert für eine unbekannte Objekt-ID. */
    int DEFAULT_OBJECT_ID = INDEX_NICHT_GEFUNDEN;

    /** Standardwert für mindeste werte in einem Array. */
    int MERGE_MIN = 2;

    int ZWEI = 2;

    int EINS = 1;

    int MINUS_EINS = -1;

    /* ============================================================================
     * CSV / Parsing
     * ============================================================================ */

    /** Pfad zur CSV-Datei mit den Windkraftanlagen. */
    String CSV_DATEI = "Windkraftanlagen_DE.csv";

    /** CSV-Headerkennung der ersten Spalte. */
    String CSV_HEADER_OBJECTID = "OBJECTID";

    /** Trennzeichen der CSV-Datei (als String, z.B. für split). */
    String CSV_TRENNZEICHEN = ",";

    /** Trennzeichen der CSV-Datei (als char, für manuelles Parsen). */
    char CSV_TRENNZEICHEN_CHAR = ',';

    /** Zeichen, mit dem Textfelder in der CSV-Datei begrenzt werden. */
    char CSV_TEXT_BEGRENZER = '\"';

    /** Öffnende Klammer als Zeichen. */
    char ZEICHEN_KLAMMER_AUF = '(';

    /** Schließende Klammer als Zeichen. */
    char ZEICHEN_KLAMMER_ZU = ')';

    /** Non-breaking space (kommt in CSV häufig vor). */
    char ZEICHEN_NBSP = '\u00A0';

    /** Normales Leerzeichen als Zeichen. */
    char ZEICHEN_SPACE = ' ';

    /** Regex: "kein Zeichen ist Ziffer" (zum Herausfiltern von Zahlen). */
    String REGEX_NICHT_ZIFFER = "\\D";

    /** Regex: beliebige Whitespaces. */
    String REGEX_WHITESPACE = "\\s+";

    /* ============================================================================
     * Geodaten / Distanzen
     * ============================================================================ */

    /** Erdradius in Kilometern für die Haversine-Formel. */
    float ERDRADIUS_KM = 6371.0f;

    /** Maximal erlaubter Betrag des Breitengrads. */
    float MAX_BREITENGRAD_ABS = 90.0f;

    /** Maximal erlaubter Betrag des Längengrads. */
    float MAX_LAENGENGRAD_ABS = 180.0f;

    /** Korrekturfaktor für fehlerhafte Koordinaten (z.B. 48815 -> 48.815). */
    float KOORDINATEN_KORREKTUR_FAKTOR = 1000.0f;

    /** Standard-Minimalabstand (Epsilon) für Redundanzprüfung in km. */
    float STANDARD_EPSILON_KM = 1.0f;

    /** Standard-Reichweite zwischen zwei Windparks für eine direkte Kante in km. */
    float STANDARD_REICHWEITE_KM = 20.0f;

    /* ============================================================================
     * Wartungsplanung (Teilaufgabe 6)
     * ============================================================================ */

    /** Wartungsdauer pro Windrad (Aufgabenstellung: 2 Stunden pro Windrad). */
    float WARTUNG_STUNDEN_PRO_WINDRAD = 2.0f;

    /** Arbeitsbeginn (08:00). */
    float ARBEITSBEGINN_UHR = 8.0f;

    /** Arbeitsende (16:00). */
    float ARBEITSENDE_UHR = 16.0f;

    /** Fahrt Beginn (16:00). */
    float FAHRT_BEGINN_UHR = 16.0f;

    /** Fahrtende (maximal bis 18:00). */
    float FAHRT_ENDE_UHR = 18.0f;

    /** Durchschnittsgeschwindigkeit in km/h. */
    float FAHRTGESCHWINDIGKEIT_KMH = 60.0f;

    float FAHRTGESCHWINDIGKEIT_SCHNELL_KMH = 120.0f;

    float DISTANZ_SCHNELL_KM = 120.0f;

    /* ============================================================================
     * Graph / Ausgabe
     * ============================================================================ */

    /** Maximale Anzahl Graph-Knoten, die als Ausgabe gezeigt werden. */
    int MAX_GRAPH_AUSGABE_KNOTEN = 35;

    /* ============================================================================
     * Zeitmessung
     * ============================================================================ */

    /** Umrechnung Nanosekunden -> Millisekunden. */
    long CONVERSION_NANO_TO_MILLI = 1_000_000L;

    /* ============================================================================
     * CSV-Spaltenindizes (0-basiert)
     * ============================================================================ */

    int CSV_COL_OBJECTID = 0;
    int CSV_COL_NAME = 1;
    int CSV_COL_BAUJAHR = 2;
    int CSV_COL_GESAMTLEISTUNG = 3;
    int CSV_COL_ANZAHL = 4;
    int CSV_COL_TYP = 5;
    int CSV_COL_ORT = 6;
    int CSV_COL_LANDKREIS = 7;
    int CSV_COL_BREITENGRAD = 8;
    int CSV_COL_LAENGENGRAD = 9;
    int CSV_COL_BETREIBER = 10;
    int CSV_COL_BEMERKUNGEN = 11;

}
