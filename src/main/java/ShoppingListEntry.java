public class ShoppingListEntry {
    private final String EAN;
    private String storeId;
    private String DATE;

    public ShoppingListEntry(String EAN, String storeId, String DATE){
        this.EAN = EAN;
        this.storeId = storeId;
        this.DATE = DATE;
    }

    public String getEAN(){
        return this.EAN;
    }

    public String getStoreId(){
        return this.storeId;
    }

    public String getDATE(){
        return this.DATE;
    }
}
