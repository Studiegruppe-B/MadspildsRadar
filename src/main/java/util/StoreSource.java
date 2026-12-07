package util;
import java.util.List;

public interface StoreSource {
    List<StoreData> fetchStores(int zip);
}
