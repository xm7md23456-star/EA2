package util;

import model.WindPark;
import res.Konstanten;

import java.util.List;
import java.util.Map;


/**
 * Service für Teilaufgabe 5:
 * - Graph über alle Anlagen aufbauen (Adjazenzliste)
 * - fehlende Gesamtleistung aus Nachbarschaft ableiten
 */



public class GraphService {



    /**
     * Baut einen Graphen (Kante wenn Distanz <= STANDARD_REICHWEITE_KM)
     * und ergänzt fehlende Gesamtleistungen mit einem einfachen Nachbarschafts-Ansatz.
     *
     * Strategie (begründet in EA-Kommentaren):
     * - Annahme: In einem Radius herrschen ähnliche Windverhältnisse (Aufgabe).
     * - Wenn Leistung fehlt, verwenden wir Durchschnitt (MW pro Windrad) der Nachbarn.
     * - Danach: Leistung = avgProRad * eigeneAnzahl.
     *
     * Vorbedingung:
     * - parks != null
     *
     * Nachbedingung:
     * - Einige Parks können nun gesamtleistungMW != null haben.
     * - Rückgabe ist Anzahl der ergänzten Parks.
     *
     * @param parks alle Parks
     * @return Anzahl ergänzter Einträge
     */
    public Graph baueGraph(List<WindPark> parks) {

        Graph graph = new Graph();

        for (int i = 0; i < parks.size(); i++) {
            WindPark a = parks.get(i);
            if (a.getGeoPosition() == null) {
                continue;
            }
            for (int j = i + 1; j < parks.size(); j++) {
                WindPark b = parks.get(j);
                if (b.getGeoPosition() == null) continue;


                double dist = Graph.berechneDistanzKm(a.getGeoPosition().getBreitengrad(), a.getGeoPosition().getLaengengrad(),
                        b.getGeoPosition().getBreitengrad(), b.getGeoPosition().getLaengengrad());

                if (dist <= Konstanten.STANDARD_REICHWEITE_KM) {
                    graph.addEdge(a, b);
                }
            }

        }
        return graph;
    }




    /**
     * Ergänzt fehlende Gesamtleistung (MW) aus Nachbarn:
     * Durchschnitt "MW pro Windrad" der Nachbarn wird berechnet und mit eigener Anzahl multipliziert.
     * Vorbedingung:
     * - parks != null
     * - graph != null
     *
     * Nachbedingung:
     * - Rückgabewert = Anzahl der Parks, deren gesamtleistungMW gesetzt wurde
     */
    public int ergaenzeLeistung(List<WindPark> parks, Graph graph) {

        int ergaenzt = 0;

        for (WindPark p : parks){
            if(p.getGesamtleistungMW() != null)continue;

            if(p.getAnzahlGesamt() == null || p.getAnzahlGesamt() == 0)continue;

            double sumAvg = 0.0;
            int countAvg = 0;

            List<WindPark> nachbarn = holeNachbarn(graph, p);
            if (nachbarn == null)continue;

            for(WindPark n : nachbarn){
                if(n.getGesamtleistungMW() == null)continue;
                if(n.getAnzahlGesamt() == null || n.getAnzahlGesamt() == 0)continue;

                sumAvg += n.getGesamtleistungMW() / n.getAnzahlGesamt();
                countAvg++;

                if (countAvg > 0) {
                    double avg = sumAvg / countAvg;
                    p.setGesamtleistungMW(avg * p.getAnzahlGesamt());
                    ergaenzt++;
                }

            }
        }
        return ergaenzt;
    }



/**
 * Hilfsmethode: holt die Nachbarn aus der Adjazenzliste
 *
 * Vorbedingung:
 * - graph != null
 *
 * Nachbedingung:
 * -RRückgabe kann null sein, wenn der Knoten im Graph nicht vorahnden sind
 */
private List<WindPark> holeNachbarn(Graph graph, WindPark park){
    Map<WindPark, List<WindPark>> adjazenzListe = graph.getAdjazenzListe();
    return adjazenzListe.get(park);
}


}
