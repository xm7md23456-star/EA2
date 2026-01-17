package res;

/**
 * Enthält alle Text-Konstanten für Konsolen-Ausgaben und Formatstrings.
 * <p>
 * Motivation:
 * - In der EA sollen Literale im Code vermieden werden.
 * - Texte werden zentral gesammelt, damit Änderungen einfacher und konsistenter sind.
 * <p>
 * Vorbedingung: -
 * Nachbedingung: -
 */
public interface TextKonstanten {

    /* ============================================================================
     * Allgemein
     * ============================================================================ */

    String TXT_TRENNLINIE = "------------------------------------------------------------";
    String TXT_TITEL = "PROG EA – Windkraftanlagen (Teilaufgaben 1–6)";
    String TXT_ENDE = "Programm beendet.";
    String TXT_LEER = "";

    String TXT_FRAGEZEICHEN = "?";

    /* ============================================================================
     * Teilaufgaben
     * ============================================================================ */

    String TXT_T1 = "Teilaufgabe 1: CSV laden";
    String TXT_T2 = "Teilaufgabe 2: Koordinaten prüfen und korrigieren";
    String TXT_T3 = "Teilaufgabe 3: Sortieren (verschiedene Kriterien)";
    String TXT_T4 = "Teilaufgabe 4: Südlichste / stärkste / meisten Räder / Summe";
    String TXT_T5 = "Teilaufgabe 5: Graph bauen + fehlende Leistung ableiten";
    String TXT_T6 = "Teilaufgabe 6: Wartungsplanung (interaktiv)";

    /* ============================================================================
     * Controller-Ausgaben (Ablauf)
     * ============================================================================ */

    String TXT_FEHLER_CSV_PREFIX = "Fehler beim Lesen der CSV-Datei: ";
    String TXT_ZEIT_CSV_LADEN = "Zeit CSV-Laden (inkl. Parsing)";
    String TXT_LABEL_ANZAHL_EINGELESEN = "Anzahl eingelesener Datensätze: ";
    String TXT_LABEL_ANZAHL_NACH_REDUNDANZ = "Anzahl nach Entfernen redundanter Windparks: ";
    String TXT_LABEL_ANZAHL_NACH_KORREKTUR = "Anzahl die korrigierte Koordinaten: ";
    String TXT_ZEIT_KOORD_REDUNDANZ = "Zeit Koordinaten-Korrektur + Redundanz";
    String TXT_ZEIT_SORT_WINDRAEDER_NAME = "Zeit Sortierung (Windräder + Name)";
    String BEISPIELE_WINDRAEDER_NAME = "Beispiele (Windräder + Name):";
    String TXT_ZEIT_SORT_LEISTUNG = "Zeit Sortierung (Leistung absteigend)";
    String TXT_TOP_BEISPIELE_LEISTUNG = "Top-Beispiele (Leistung):";
    String TXT_ZEIT_ANALYSE = "Zeit Analyse (4 Methoden)";
    String TXT_LABEL_SUEDLICHSTER = "Südlichster: ";
    String TXT_LABEL_HOECHSTE_LEISTUNG = "Höchste Gesamtleistung: ";
    String TXT_LABEL_MEISTE_RAEDER = "Meiste Windräder: ";
    String TXT_LABEL_SUMME_LEISTUNG = "Summe bekannter Gesamtleistungen: ";

    String TXT_LEISTUNG_ERGAENZT = "Leistung ergänzt";
    String TXT_WARTUNGSPLAN_ERSTELLT = "Wartungsplanung erstellt";

    String TXT_START_LABEL = "Start: ";
    String TXT_TAG_PREFIX = "Tag ";

    /* ============================================================================
     * Eingaben / Interaktion
     * ============================================================================ */

    String TXT_FRAGE_HERSTELLER = "Bitte Hersteller eingeben: ";
    String TXT_HERSTELLER_NICHT_GEFUNDEN = "Kein passender Hersteller gefunden.";
    String TXT_FRAGE_STARTPARK = "Bitte Start-Windparkname (oder Teilstring) eingeben: ";
    String TXT_NICHT_GEFUNDEN = "Kein passender Windpark gefunden.";
    String TXT_HINWEIS_MEHRERE_TREFFER = "Mehrere Treffer – verwende: ";

    /* ============================================================================
     * Graph-Ausgabe (Teilaufgabe 5)
     * ============================================================================ */

    String TXT_GRAPH_KONSTRUIERE = "Konstruiere Graph mit maximaler Entfernung von ";
    String TXT_GRAPH_IN = "Graph in ";
    String TXT_GRAPH_KONSTRUIERT = " konstruiert";
    String TXT_ANZAHL_ANLAGEN = "Anzahl an Anlagen: ";
    String TXT_GRAPH_AUSZUG_HINWEIS = "(Auszug)";
    String TXT_ERGAENZTE_LEISTUNG = "Ergänzte Windparks ohne Gesamtleistung: ";

    /* ============================================================================
     * Wartungsplanung (Teilaufgabe 6)
     * ============================================================================ */

    String TXT_WARTUNGSPLAN = "Wartungsplan";
    String TXT_GESAMTDAUER = "Gesamtdauer";
    String TXT_WARTUNG = "Wartung";
    String TXT_FAHRT = "Fahrt";
    String TXT_ZWISCHENHALT = "Zwischenhalt (Die Zeit reicht nicht)";
    String TXT_WARTEN = "Warten";

    /* ============================================================================
     * Häufige Textbausteine / Formatierungen
     * ============================================================================ */

    String TXT_LFCR = "\r\n";
    String TXT_SPACE = " ";
    String TXT_KOMMA = ", ";
    String TXT_ARROW_RIGHT = " --> ";
    String TXT_MS = " ms";
    String TXT_KM = " km";
    String TXT_STUNDEN = " Stunden";
    String TXT_UHR = " Uhr";

    String TXT_DOPPELPUNKT = ":";
    String TXT_DOPPELPUNKT_SPACE = ": ";
    String TXT_PUNKT = ".";

    String TXT_PREFIX_MELDUNG = " - ";
    String TXT_PREFIX_BEISPIEL = " * ";
    String TXT_ZEITSPANNE_TRENNER = "-";
    String TXT_EINRUECKUNG_ZWEI = "  ";

    String TXT_KLAMMER_AUF = "(";
    String TXT_KLAMMER_ZU = ")";

    String TXT_UNBEKANNT = "unbekannt";
    String TXT_NICHT_BESTIMMBAR = "nicht bestimmbar";

    String TXT_UNBEKANNT_MW = "unbekannt MW";
    String TXT_UNBEKANNT_ANZAHL_WINDRAEDER = "unbekannte Anzahl Windräder";
    String TXT_WINDRAEDER = "Windräder";
    String TXT_WINDRAEDER_SUFFIX = " Windräder";

    String TXT_X = "x";

    /* ============================================================================
     * Exception-/Fehlermeldungen
     * ============================================================================ */

    String TXT_FEHLER_TURBINENGRUPPE_NULL = "Gruppe darf nicht null sein!";

    String TXT_EXCEPTION_PLANUNG_PREFIX = "Planung kann nicht fortschreiten (keine Aktionen am Tag ";
    String TXT_EXCEPTION_PLANUNG_SUFFIX = ")";

    /* ============================================================================
     * Format-Strings
     * ============================================================================ */

    String FMT_MW_ZWEI_NACHKOMMA = "%.2f MW";
    String FMT_WINDPARK_KURZINFO = "%s (%s, %s) – %s, %s";
    String FMT_GEO_POSITION = "GeoPosition(%.6f,%.6f)";
    String FMT_KOORDINATEN_KORRIGIERT = "Korrigierte Koordinate für Windpark '%s': (%.4f ; %.4f) -> (%.4f ; %.4f) [Faktor 1000 korrigiert]";

    String FMT_TURBINENGRUPPE_TOSTRING = "%s (%d%s, Baujahr %s)";

    String FMT_WINDPARK_TOSTRING =
            "Windpark{ID=%d, Name='%s', Baujahr='%s', GesamtleistungMW=%s, AnzahlGesamt=%s, Ort='%s', Landkreis='%s', Position=%s, Betreiber='%s', Bemerkungen='%s', TurbinenGruppen=%s}";
}
