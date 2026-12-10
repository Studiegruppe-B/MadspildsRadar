package main;

import java.util.Objects;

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

    private String getStoreName() {
        try {
            return WasteRadar.stores.get(storeId).getName();
        } catch (RuntimeException e) {
            return "Unknown Store";
        }
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PriceObservation other
                && price == other.price
                && Objects.equals(observedAt, other.observedAt)
                && Objects.equals(storeId, other.storeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(price, observedAt, storeId);
    }

    @Override
    public String toString() {
        return price + " kr at " + getStoreName() + " (" + observedAt + ")";
    }
}
