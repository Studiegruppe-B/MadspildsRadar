package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Store {
    private final String name;
    private final String id;
    private final String city;
    private final String street;
    private int zip;
    private Map<String, Offer> offers;

    public Store(String name, String id, String city, String street, int zip){
        this.name = name;
        this.id = id;
        this.city = city;
        this.street = street;
        this.zip = zip;
    }

    public Store(String name, String id, String city, String street, int zip, List<Offer> offers){
        this(name,id,city,street,zip);
        for (Offer o : offers){
            this.addOffer(o);
        }
    }

    public void addOffer(Offer offers){
        this.offers.put(offers.getEan(),offers);
    }

    //Smider et product i Store Map for hvert product i List. Er træt, men kan pt ikke lige se hvorfor det er smart.

    public Offer getOffer(String ean){
        return offers.get(ean);
    }

    public List<Offer> getOffers(){
        return new ArrayList<>(this.offers.values());
    }

    public boolean hasOffer(String ean){
        return this.offers.containsKey(ean);
    }

    public String getAdresse(){
        return this.city + "," + this.street;
    }

    public String getName(){
        return this.name;
    }

    public String getId(){
        return this.id;
    }

    public String getCity(){
        return this.city;
    }

    public String getStreet(){
        return this.street;
    }

    public int getZip(){
        return this.zip;
    }









}
