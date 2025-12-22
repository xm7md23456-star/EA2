package model;


/**
 * Diese Klasse reprasentiert eine Gruppe von windraedern gleichen Typs
 * innerhalb eines Windparks.
 *
 *
 */

public class TurbinenGruppe {

    // Typbezeichnung des Windrads
    private final String typBezeichnung;

    // Anzahl der Windräder dieser Typ.
    private final int anzahl;

    //Baujahr dieser Gruppe (kann sich von der Park-Gesamtinbetriebnahme unterscheiden).
    private final String baujahr;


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

    @Override
    public String toString(){
        return String.format("%s (%dx, Baujahr %s))",
                typBezeichnung,
                anzahl,
                baujahr != null ? baujahr : "unbekannt");
    }
}
