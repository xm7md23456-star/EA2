package model;

import res.TextKonstanten;

/**
 * Modellklasse für eine Turbinen-Gruppe innerhalb eines Windparks.
 * <p>
 * Eine Gruppe beschreibt Windräder gleichen Typs (z.B. bei Erweiterungen).
 */
public final class TurbinenGruppe implements TextKonstanten {

    private final String typBezeichnung;
    private final int anzahl;
    private final String baujahr;

    /**
     * Erstellt eine Turbinen-Gruppe.
     * <p>
     * Vorbedingung:
     * - typBezeichnung != null
     * - anzahl >= 0
     * <p>
     * Nachbedingung:
     * - Das Objekt ist unveränderlich initialisiert.
     *
     * @param typBezeichnung Typbezeichnung des Windrads
     * @param anzahl Anzahl der Windräder dieser Gruppe
     * @param baujahr Baujahr (kann null sein)
     */
    public TurbinenGruppe(String typBezeichnung, int anzahl, String baujahr) {

        this.typBezeichnung = typBezeichnung;
        this.anzahl = anzahl;
        this.baujahr = baujahr;
    }

    public String getTypBezeichnung() {
        return typBezeichnung;
    }

    public int getAnzahl() {
        return anzahl;
    }

    public String getBaujahr() {
        return baujahr;
    }

    /**
     * Liefert eine lesbare Darstellung.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe ist nicht null.
     *
     * @return String-Darstellung
     */
    @Override
    public String toString() {
        String baujahrText = (baujahr != null) ? baujahr : TXT_UNBEKANNT;
        return String.format(FMT_TURBINENGRUPPE_TOSTRING, typBezeichnung, anzahl, TXT_X, baujahrText);
    }
}
