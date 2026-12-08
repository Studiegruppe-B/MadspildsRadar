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
        wasteRadar.loadProducts();
        wasteRadar.loadStores();

        for (Product p : wasteRadar.getProductsByEAN().values()) {
            System.out.println(p.getDescription());
        }

        for (Store s : wasteRadar.getStores().values()) {
            System.out.println(s.getName());
            for (Offer o : s.getOffers()) {
                System.out.println(o.getEan());
                System.out.println(o.getProduct().getImageUrl() + " " + o.getProduct().getDescription() + " " + o.getprice());
            }
        }
    }
}