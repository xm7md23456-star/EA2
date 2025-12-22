package res;

/**
 * Enthält alle Text-Konstanten für Konsolen-Ausgaben.
 *
 * Motivation:
 * - In der EA sollen Literale vermieden werden.
 * - Texte werden zentral gesammelt, damit Änderungen einfacher sind.
 *
 * Vorbedingung: -
 * Nachbedingung: -
 */
public interface TextKonstanten {

    // ===== Allgemein =====
    String TXT_TRENNLINIE = "------------------------------------------------------------";
    String TXT_TITEL = "PROG EA – Windkraftanlagen (Teilaufgaben 1–6)";
    String TXT_ENDE = "Programm beendet.";

    // ===== Teilaufgaben =====
    String TXT_T1 = "Teilaufgabe 1: CSV laden";
    String TXT_T2 = "Teilaufgabe 2: Koordinaten prüfen und korrigieren";
    String TXT_T3 = "Teilaufgabe 3: Sortieren (verschiedene Kriterien)";
    String TXT_T4 = "Teilaufgabe 4: Südlichste / stärkste / meisten Räder / Summe";
    String TXT_T5 = "Teilaufgabe 5: Graph bauen + fehlende Leistung ableiten";
    String TXT_T6 = "Teilaufgabe 6: Wartungsplanung (interaktiv)";

    // ===== Eingaben =====
    String TXT_FRAGE_STARTNAME = "Bitte Start-Windparkname (oder Teilstring) eingeben: ";
    String TXT_NICHT_GEFUNDEN = "Kein passender Windpark gefunden.";
}