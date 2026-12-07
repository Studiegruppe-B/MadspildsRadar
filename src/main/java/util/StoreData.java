package util;

import java.util.List;

public record StoreData(String id, String name, String city, String street, int zip, List<ClearanceData> offers) {
}
