package view;

import control.EaAblaufController;

/**
 * Einstiegspunkt des Programms.
 *
 * WICHTIG:
 * - Diese Klasse enthält ABSICHTLICH keine Programmlogik.
 * - Die main-Methode soll so kurz wie möglich sein (2–3 Zeilen),
 *   damit klar ist: Die Logik steckt in Controller/Services (MVC).
 *
 * Vorbedingung:
 * - Keine.
 *
 * Nachbedingung:
 * - Das Programm wurde gestartet, die Konsole übernimmt Interaktion/Ausgabe.
 */
public final class Main {

    /**
     * Startet die komplette Anwendung.
     *
     * Vorbedingung:
     * - args != null (Standard bei Java).
     *
     * Nachbedingung:
     * - Der Programmablauf (Teilaufgaben 1–6) wurde durch den Ablaufcontroller gestartet.
     *
     * @param args Kommandozeilenargumente (werden in dieser EA nicht benötigt).
     */
    public static void main(String[] args) {
        EaAblaufController controller = new EaAblaufController();
        controller.starteProgramm();
    }
}