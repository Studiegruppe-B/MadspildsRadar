package main;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PriceHistoryTest {
    WasteRadar wasteRadar;

    @BeforeEach
    void beforeEach() {
        wasteRadar = new WasteRadar();
        wasteRadar.load();
    }

    @Test
    void getObservations() {
        for (Product p : wasteRadar.getProductCatalog().all()) {
            for (PriceObservation o : p.getPriceHistory().getObservations()) {
                System.out.println(p.getDescription() + " " + o.getPrice() + " " + o.getObservedAt());
            }
        }
    }
}