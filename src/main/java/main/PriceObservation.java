package main;

public class PriceObservation {
    private final String EAN;
    private int price;
    private String observedAt;
    private String storeId;


    public PriceObservation(String EAN, int price, String observedAt, String storeId){
        this.EAN = EAN;
        this.price = price;
        this.observedAt = observedAt;
        this.storeId = storeId;
    }

    public String getObservedAt(){
        return this.observedAt;
    }

    public String getStoreId(){
        return this.storeId;
    }

    public String getEAN(){
        return this.EAN;
    }

    public int getPrice(){
        return this.price;
    }



}
