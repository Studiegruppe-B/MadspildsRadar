package util;


import java.util.ArrayList;
import java.util.List;

public class FakeSource implements StoreSource {
    private static final List<StoreData> STORES = List.of(
            new StoreData("netto-1", "Netto Lindebakken", "Allerød", "Lindebakken 2", 3450, List.of(
                    clearance("5700000000001", "Letmælk 1L",                12.95, "Date1"),
                    clearance("5700000000008", "Hakket oksekød 8-12% 500g", 49.95, "Date1"),
                    clearance("5700000000008", "Laksefilet 250g",           54.00, "Date1"),
                    clearance("5700000000007", "Græsk yoghurt 10% 1kg",     20.00, "Date1")
            )),
            new StoreData("netto-2", "Netto Kongevejen", "Allerød", "Kongevejen 14", 3450, List.of(
                    clearance("5700000000001", "Letmælk 1L",                12.95, "Date1"),
                    clearance("5700000000007", "Græsk yoghurt 10% 1kg",     32.00, "Date1")
            )),
            new StoreData("foetex-1", "føtex Allerød", "Allerød", "Allerød Stationsvej 5", 3450, List.of(
                    clearance("5700000000006", "Kyllingebryst 400g",        45.00, "Date1"),
                    clearance("5799999999999", "Frikadeller 8 stk",         39.95, "Date1")
            )),
            new StoreData("netto-3", "Netto Hillerød", "Hillerød", "Slotsgade 8", 3400, List.of(
                    clearance("5700000000003", "Smør 250g",                 24.95, "Date1")
            ))
    );



    @Override
    public List<StoreData> fetchStores(int zip) {
        List<StoreData> storeData = new ArrayList<>();

        for (StoreData d : STORES) {
            if (d.zip() == zip) {
                storeData.add(d);
            }
        }
        return storeData;
    }

    private static ClearanceData clearance(String ean, String description, double price, String date) {
        return new ClearanceData(ean, description, price, "https://example.com/img/" + ean + ".jpg", date);
    }
}
