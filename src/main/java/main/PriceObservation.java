package main;

public class PriceObservation {
    private double price;
    private String observedAt;


    public PriceObservation(double price, String observedAt){
        this.price = price;
        this.observedAt = observedAt;
    }

    public String getObservedAt(){
        return this.observedAt;
    }

    public double getPrice(){
        return this.price;
    }



}
