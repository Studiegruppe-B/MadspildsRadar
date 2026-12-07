package util;

import main.Store;

import java.util.List;
import java.util.Map;

public class SallingAPI implements StoreSource{
    @Override
    public List<StoreData> fetchStores(int zip) {
        return List.of();
    }
}
