package main;

public class PriceObservation {
    private final double price;
    private final String observedAt;
    private final String storeId;

    public PriceObservation(double price, String observedAt, String storeId){
        this.price = price;
        this.observedAt = observedAt;
        this.storeId = storeId;
    }

    public String getObservedAt(){
        return this.observedAt;
    }

    public double getPrice(){
        return this.price;
    }

    public String getStoreId() {
        return storeId;
    }
}
