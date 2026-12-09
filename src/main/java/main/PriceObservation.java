package main;

public class PriceObservation {
    private int price;
    private String observedAt;
    private String storeId;


    public PriceObservation(int price, String observedAt, String storeId){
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

    public int getPrice(){
        return this.price;
    }



}
