package util;

import res.Konstanten;

public class StopUhr {

    /**
     <p>Die Klasse Stopwatch ermöglicht es der nutzenden Person, die benötigte
     Rechenzeit zwischen zwei
     Referenzpunkten auszugeben. Der erste Referenzpunkt wird bereits beim Erstellen
     von einem Objekt gesetzt.</p>

     @author Keno Albers
     @version 1.0
     */

    //------Attribute------
    // Die Startzeit der Stoppuhr
    /**
         Startzeit
     */
    private long startTime;

        //------Konstruktor-----
    /**
     <p>Bei der Erstellung eines Objekts wird die Zeit zwischengespeichert.</p>
     */
    public StopUhr()
    {
        startTime = System.nanoTime();
    }

        //------Methode-----
        /**
         <p>Setze die Stoppuhr auf eine neue Runde. Dabei wird die Startzeit
         wieder auf den Zeitpunkt
         des Methodenaufrufs gesetzt.</p>

         <p>Vorbedingung: Ein Objekt der Stopwatch existiert.</p>
         <p>Nachbedingung: Die Referenzzeit wird auf den Zeitpunk des
         Methodenaufrufs gesetzt.</p>
         */
        public void setNewStartTime()
        {
            // Setze die Startzeit auf die aktuelle Zeit bei dem Methodenaufruf.
            this.setStartTime(System.nanoTime());
            }
        /**
         <p>Berechne die benötigte Zeit seit Erstellung des Stopwatch Objektes
         oder dem letzten Abrufen der Zeit</p>

         <p>Vorbedingung: Ein Objekt der Stopwatch existiert.</p>

         <p>Nachbedingung: Die Zeit wird in Millisekunden zurückgegeben</p>

         @return Benötigte Zeit seit Programmstart/ Methodenaufruf
         */
        public long getTimeSinceLastMethodCall()
        {
            // Speichere die Zeit zwischen.
            long requiredTime = (System.nanoTime()-this.getStartTime()) /
                    Konstanten.CONVERSION_NANO_TO_MILLI;
            // Setze eine neue Startzeit.
            setNewStartTime();
            // Gib die benötigte Zeit zurück.
            return requiredTime;
            }

        //-------Getter-und-Setter-----
        public long getStartTime()
        {
            return startTime;
        }
        public void setStartTime(long startTime)
        {
            this.startTime = startTime;
            }

    }
