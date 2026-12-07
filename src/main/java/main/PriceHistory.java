package main;

import java.util.*;

public class PriceHistory {
    private final List<PriceObservation> history = new ArrayList<>();

    public void record(PriceObservation observation){
        this.history.add(observation);
    }

    public List<PriceObservation> getObservations(){
        return Collections.unmodifiableList(history);
    }
}
