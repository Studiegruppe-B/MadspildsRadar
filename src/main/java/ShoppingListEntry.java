public class ShoppingListEntry {
    private final String EAN;
    private String storeId;
    private String date;

    public ShoppingListEntry(String EAN, String storeId, String date){
        this.EAN = EAN;
        this.storeId = storeId;
        this.date = date;
    }

    public String getEAN(){
        return this.EAN;
    }

    public String getStoreId(){
        return this.storeId;
    }

    public String getDate(){
        return this.date;
    }
}
