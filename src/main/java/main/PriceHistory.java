package main;

import java.util.*;

public class PriceHistory {
    private final List<PriceObservation> history = new ArrayList<>();

    public void record(PriceObservation observation){
        this.history.add(observation);
    }

    public boolean recordIfChanged(PriceObservation observation) {
        for (int i = history.size() - 1; i >= 0; i--) {
            PriceObservation previous = history.get(i);
            if (Objects.equals(previous.getStoreId(), observation.getStoreId())) {
                if (previous.getPrice() == observation.getPrice()) {
                    return false;
                }
                break;
            }
        }
        history.add(observation);
        return true;
    }

    public List<PriceObservation> getObservations(){
        return Collections.unmodifiableList(history);
    }

    public PriceObservation getLatest() {
        return history.isEmpty() ? null : history.getLast();
    }

    public PriceObservation getPrevious() {
        if (history.size() < 2) {
            return null;
        }
        return history.get(history.size() - 2);
    }
}
