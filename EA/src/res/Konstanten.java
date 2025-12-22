package res;


//Dieses Interface enthält alle globalen Konstanten.

public interface Konstanten {

    // Pfad zur CSV-Datei mit den Windkraftanlagen.
    String CSV_DATEI = "Windkraftanlagen_DE.csv";

    // Trennzeichen der CSV-Datei.
    String CSV_TRENNZEICHEN = ",";

    // Zeichen, mit dem Textfelder in der CSV-Datei begrenzt werden.
    char CSV_TEXT_BEGRENZER = '\"';

    char CSV_TEXT_BEGR_BEGNNN = '(';

    char CSV_TEXT_BEGR_ENDE = ')';

    // Erdradius in Kilometern für die Haversine-Formel.
    double ERDRADIUS_KM = 6371.0;

    // Standard-Minimalabstand (Epsilon) für Redundanzprüfung in km.
    double STANDARD_EPSILON_KM = 1.0;

    //  Standard-Reichweite zwischen zwei Windparks für eine direkte Kante in km.
    double STANDARD_REICHWEITE_KM = 30.0;

    long CONVERSION_NANO_TO_MILLI = 1_000_000;


}

