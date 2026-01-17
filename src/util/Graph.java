package util;

import model.WindPark;
import res.Konstanten;
import res.TextKonstanten;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Diese Klasse implementiert einen ungerichteten Graphen auf Basis einer Adjazenzliste.
 * <p>
 * Begründete Wahl der Datenstruktur (Teilaufgabe 5):
 * - Eine Adjazenz-Matrix würde bei tausenden Anlagen extrem viele "0"-Einträge enthalten
 *   (sparse Graph) und dadurch Speicher verschwenden.
 * - Die Adjazenzliste speichert nur existierende Kanten und ist damit platzsparender.
 * - Die Nachbarschaft eines Knotens ist direkt verfügbar.
 * <p>
 * Implementierungsdetails:
 * - Adjazenzliste als Map
 * - Nachbarn als Set, damit Duplikate ausgeschlossen werden
 */
public class Graph {

    /** Adjazenzliste: zu jedem Windpark (Knoten) eine Menge benachbarter Windparks. */
    private final Map<WindPark, Set<WindPark>> adjazenzListe = new HashMap<>();

    /**
     * Fügt einen Knoten dem Graphen hinzu, falls er noch nicht existiert.
     * <p>
     * Vorbedingung:
     * - park != null
     * <p>
     * Nachbedingung:
     * - park ist als Schlüssel in der Adjazenzliste vorhanden.
     *
     * @param park Windpark, der als Knoten aufgenommen werden soll
     */
    public void addKnoten(WindPark park) {
        adjazenzListe.putIfAbsent(park, new HashSet<>());
    }

    /**
     * Fügt eine ungerichtete Kante zwischen zwei Windparks hinzu.
     * Beide Windparks werden als Knoten aufgenommen, falls noch nicht vorhanden.
     * <p>
     * Vorbedingung:
     * - a != null
     * - b != null
     * <p>
     * Nachbedingung:
     * - a ist in der Nachbarschaft von b und umgekehrt.
     *
     * @param a erster Windpark
     * @param b zweiter Windpark
     */
    public void addEdge(WindPark a, WindPark b) {

        addKnoten(a);
        addKnoten(b);

        adjazenzListe.get(a).add(b);
        adjazenzListe.get(b).add(a);
    }

    /**
     * Gibt die Adjazenzliste als Map zurück.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe ist nicht null.
     * - Die Map darf außerhalb der Klasse nicht verändert werden.
     *
     * @return unveränderliche Sicht auf die Adjazenzliste
     */
    public Map<WindPark, Set<WindPark>> getAdjazenzListe() {
        return Collections.unmodifiableMap(adjazenzListe);
    }

    /**
     * Liefert die Nachbarn eines Knotens.
     * <p>
     * Vorbedingung:
     * - park != null
     * <p>
     * Nachbedingung:
     * - Rückgabe ist niemals null (falls park nicht existiert -> leere Menge).
     *
     * @param park Windpark
     * @return unveränderliche Menge der Nachbarn
     */
    public Set<WindPark> getNachbarn(WindPark park) {

        Set<WindPark> nachbarn = adjazenzListe.get(park);
        if (nachbarn == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(nachbarn);
    }

    /**
     * Berechnet die Distanz zwischen zwei Geo-Positionen mittels Haversine-Formel.
     * <p>
     * Vorbedingung:
     * - Alle Breitengrad- und Längengrad-Werte sind gültig.
     * <p>
     * Nachbedingung:
     * - Liefert die Entfernung in Kilometern zurück.
     *
     * @param lat1 Breitengrad des ersten Punkts
     * @param lon1 Längengrad des ersten Punkts
     * @param lat2 Breitengrad des zweiten Punkts
     * @param lon2 Längengrad des zweiten Punkts
     * @return Entfernung in Kilometern
     */
    public static float berechneDistanzKm(float lat1, float lon1, float lat2, float lon2) {
        float phi1 = (float) Math.toRadians(lat1);
        float phi2 = (float) Math.toRadians(lat2);
        float deltaPhi = (float) Math.toRadians(lat2 - lat1);
        float deltaLambda = (float) Math.toRadians(lon2 - lon1);

        float halbDeltaPhi = deltaPhi / Konstanten.ZWEI_FLOAT;
        float halbDeltaLambda = deltaLambda / Konstanten.ZWEI_FLOAT;

        float sinDeltaPhi = (float) Math.sin(halbDeltaPhi);
        float sinDeltaLambda = (float) Math.sin(halbDeltaLambda);

        float a =  (sinDeltaPhi * sinDeltaPhi)
                + ((float) Math.cos(phi1) * (float) Math.cos(phi2) * sinDeltaLambda * sinDeltaLambda);

        float c = Konstanten.ZWEI_FLOAT * (float) Math.atan2( (float) Math.sqrt(a), (float) Math.sqrt(Konstanten.EINS_FLOAT - a));

        return Konstanten.ERDRADIUS_KM * c;
    }

    /**
     * Gibt eine geeignete (begrenzte) Textdarstellung des Graphen zurück.
     * <p>
     * Hinweis: Der Graph kann mehrere tausend Knoten enthalten.
     * Damit die Konsolenausgabe nicht unbrauchbar wird, wird die Ausgabe bewusst
     * auf {@link Konstanten#MAX_GRAPH_AUSGABE_KNOTEN} Knoten begrenzt.
     * <p>
     * Vorbedingung: -
     * <p>
     * Nachbedingung:
     * - Rückgabe ist ein String im Format "Knoten --> Nachbar1, Nachbar2, ...".
     *
     * @return String-Darstellung (Auszug)
     */
    @Override
    public String toString() {
        return toStringBegrenzt(Konstanten.MAX_GRAPH_AUSGABE_KNOTEN);
    }

    /**
     * Wie {@link #toString()}, aber mit frei wählbarer Obergrenze.
     * <p>
     * Vorbedingung:
     * - maxKnoten >= 0
     * <p>
     * Nachbedingung:
     * - Ausgabe enthält höchstens maxKnoten Knoten (oder weniger, falls Graph kleiner ist).
     *
     * @param maxKnoten maximale Anzahl auszugebender Knoten
     * @return String-Darstellung (Auszug)
     */
    public String toStringBegrenzt(int maxKnoten) {

        StringBuilder sb = new StringBuilder();
        sb.append(TextKonstanten.TXT_LFCR);

        List<WindPark> vertices = new ArrayList<>(adjazenzListe.keySet());
        vertices.sort((a, b) -> Integer.compare(a.getObjectId(), b.getObjectId()));

        int limit = Math.min(maxKnoten, vertices.size());
        for (int i = Konstanten.INDEX_START; i < limit; i += Konstanten.INDEX_OFFSET_NAECHSTES) {
            WindPark v = vertices.get(i);
            sb.append(formatKurz(v)).append(TextKonstanten.TXT_ARROW_RIGHT);

            Set<WindPark> nachbarn = adjazenzListe.getOrDefault(v, Collections.emptySet());
            boolean first = true;
            for (WindPark n : nachbarn) {
                if (!first) {
                    sb.append(TextKonstanten.TXT_KOMMA);
                }
                sb.append(formatKurz(n));
                first = false;
            }

            sb.append(TextKonstanten.TXT_LFCR);
        }

        if (vertices.size() > limit) {
            sb.append(TextKonstanten.TXT_GRAPH_AUSZUG_HINWEIS)
                    .append(TextKonstanten.TXT_SPACE)
                    .append(vertices.size())
                    .append(TextKonstanten.TXT_LFCR);
        }

        return sb.toString();
    }

    /**
     * Formatiert einen Windpark kurz (Knotenbezeichnung in der Adjazenzliste).
     * <p>
     * Vorbedingung:
     * - park != null
     * <p>
     * Nachbedingung:
     * - Rückgabe enthält eine kompakte Darstellung, ohne Zeilenumbrüche.
     *
     * @param park Windpark
     * @return Kurzformat
     */
    private static String formatKurz(WindPark park) {


        String ort = park.getOrt();
        if (ort == null || ort.isBlank()) {
            ort = TextKonstanten.TXT_FRAGEZEICHEN;
        }

        return park.getObjectId() + TextKonstanten.TXT_SPACE + ort;
    }
}
