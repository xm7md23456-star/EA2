package util;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import model.WindPark;
import res.Konstanten;

/**
 * Diese Klasse implementiert einen ungerichteten Graphen mit Adjazenzlisten.
 * Die Knoten im Graphen sind Windpark-Objekte, Kanten repräsentieren Verbindungen
 * (Entfernung <= gegebener Reichweite).
 *
 * @author [Name]
 */
public class Graph {
    // Adjazenzliste: Zu jedem Windpark (Knoten) eine Liste benachbarter Windparks
    private final Map<WindPark, List<WindPark>> adjazenzListe = new HashMap<>();

    /**
     * Fügt einen Knoten (Windpark) dem Graphen hinzu, falls noch nicht vorhanden.
     *
     * Vorbedingung: park != null
     * Nachbedingung: Der Windpark ist als Knoten im Graphen vorhanden.
     *
     * @param park Windpark-Knoten, der hinzugefügt werden soll
     */



    public void addKonten(WindPark park) {

            adjazenzListe.putIfAbsent(park, new ArrayList<>());

    }

    /**
     * Fügt eine ungerichtete Kante zwischen zwei Windparks hinzu.
     * Beide Windparks werden als Knoten aufgenommen, falls noch nicht vorhanden.
     *
     * Vorbedingung: a != null, b != null
     * Nachbedingung: a ist in der Nachbarschaft von b und umgekehrt.
     *
     * @param a erster Windpark
     * @param b zweiter Windpark
     */
    public void addEdge(WindPark a, WindPark b) {
        // Knoten hinzufügen, falls nötig
        addKonten(a);
        addKonten(b);
        // Nachbarschaftslisten aktualisieren
        adjazenzListe.get(a).add(b);
        adjazenzListe.get(b).add(a);
    }

    /**
     * Gibt die Adjazenzliste (Nachbarschaften) des Graphen zurück.
     * @return Map mit Windpark als Schlüssel und Liste seiner Nachbarn als Wert.
     */
    public Map<WindPark, List<WindPark>> getAdjazenzListe() {
        return adjazenzListe;
    }

    /**
     * Berechnet die Distanz zwischen zwei Geo-Positionen mittels Haversine-Formel.
     *
     * Vorbedingung: Alle Breitengrad- und Längengrad-Werte sind gültig (-90<=breit<=90, -180<=laeng<=180).
     * Nachbedingung: Liefert die Entfernung in Kilometern zurück.
     *
     * @param lat1 Breitengrad des ersten Punkts
     * @param lon1 Längengrad des ersten Punkts
     * @param lat2 Breitengrad des zweiten Punkts
     * @param lon2 Längengrad des zweiten Punkts
     * @return Entfernung in Kilometern (double)
     */
    public static double berechneDistanzKm(double lat1, double lon1, double lat2, double lon2) {
        // Umrechnung von Grad in Bogenmaß
        double phi1 = Math.toRadians(lat1);
        double phi2 = Math.toRadians(lat2);
        double deltaPhi = Math.toRadians(lat2 - lat1);
        double deltaLambda = Math.toRadians(lon2 - lon1);
        // Haversine-Formel
        double a = Math.sin(deltaPhi / 2) * Math.sin(deltaPhi / 2) +
                Math.cos(phi1) * Math.cos(phi2) *
                        Math.sin(deltaLambda / 2) * Math.sin(deltaLambda / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        // Entfernung in km
        return Konstanten.ERDRADIUS_KM * c;
    }
}