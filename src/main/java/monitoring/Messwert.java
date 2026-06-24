package monitoring;


import java.time.Instant;


//record: generiert Konstruktor, getter/setter, equals
public record Messwert (Instant zeitstempel, double wert, String typ){



}
