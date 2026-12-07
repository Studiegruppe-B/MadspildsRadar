package util;
import main.Store;

import java.util.Map;

public interface StoreSource {
    Map<String, Store> fetchStores(int zip);
}
