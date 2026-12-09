package util;

import main.Offer;
import main.Product;
import main.Store;
import main.WasteRadar;
import org.junit.jupiter.api.Test;

class SQLRepositoryTest {

    @Test
    void loadProducts() {
        WasteRadar wasteRadar = new WasteRadar();
        wasteRadar.load();

        for (Product p : wasteRadar.getProductCatalog().all()) {
            System.out.println(p.getDescription());
        }
        System.out.println(wasteRadar.getProductCatalog().all().size());

        int sum = 0;
        for (Store s : wasteRadar.getStores().values()) {
            sum += s.getOffers().size();
            for (Offer o : s.getOffers()) {
                System.out.println(o.getEan() + " " + o.getProduct().getDescription() + " " + o.getprice() + " " + o.getEndTime());
            }
        }

        System.out.println(sum);

    }
}