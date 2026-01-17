package model;

import res.Konstanten;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Modellklasse für einen Tagesplan (Tag 1, Tag 2, ...).
 */
public final class TagesPlan {

    private final int tagNr;
    private final List<WartungsAktion> aktionen = new ArrayList<>();

    /**
     * Erstellt einen neuen Tagesplan.
     * <p>
     * Vorbedingung:
     * - tagNr >= 1
     * <p>
     * Nachbedingung:
     * - Tagesplan ist initialisiert.
     *
     * @param tagNr Tagnummer beginnend bei 1
     */
    public TagesPlan(int tagNr) {

        this.tagNr = tagNr;
    }

    /**
     * Fügt eine Aktion dem Tagesplan hinzu.
     * <p>
     * Vorbedingung:
     * - aktion != null
     * <p>
     * Nachbedingung:
     * - aktion ist in der internen Liste enthalten.
     *
     * @param aktion Aktion
     */
    public void fuegeAktionHinzu(WartungsAktion aktion) {

        aktionen.add(aktion);
    }

    /**
     * Liefert eine unveränderliche Sicht auf die Aktionen.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe kann nicht modifiziert werden.
     *
     * @return Aktionen
     */
    public List<WartungsAktion> getAktionen() {
        return Collections.unmodifiableList(aktionen);
    }

    public int getTagNr() {
        return tagNr;
    }
}
