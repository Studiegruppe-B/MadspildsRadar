import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PriceHistory {
    private Map<String, List<PriceObservation>> history = new HashMap<>();

    public void record(PriceObservation observation){
        String EAN = observation.getEAN();
        if (!this.history.containsKey(EAN)){
            this.history.put(EAN, new ArrayList<>());
        }
        this.history.get(EAN).add(observation);
    }
}
