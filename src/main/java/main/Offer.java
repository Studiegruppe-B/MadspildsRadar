package main;

public class Offer {
    private final Store parent;
    private final String ean;
    private final double price;
    private final double discount;
    private final String date;
    private Product product;

    public Offer (Store parent, String ean, double price, double discount, String date, Product product){
        this.parent = parent;
        this.ean = ean;
        this.price = price;
        this.discount = discount;
        this.date = date;
        this.product = product;
    }

    public Store getParent (){
        return this.parent;
    }

    public String getEan(){
        return this.ean;
    }

    public double getprice() {
        return this.price;
    }

    public double getdiscount(){
        return this.discount;
    }

    public String getdate(){
        return this.date;
    }

    public Product getProduct() {
        return product;
    }


}
