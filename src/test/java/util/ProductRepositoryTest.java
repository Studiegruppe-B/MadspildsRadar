package util;

import main.Product;
import main.WasteRadar;
import org.junit.jupiter.api.Test;

class ProductRepositoryTest {

    @Test
    void loadProducts() {
        WasteRadar wasteRadar = new WasteRadar();
        wasteRadar.loadProducts();
        wasteRadar.loadStores();

        for (Product p : wasteRadar.getProductsByEAN().values()) {
            System.out.println(p.getDescription());
        }
    }
}