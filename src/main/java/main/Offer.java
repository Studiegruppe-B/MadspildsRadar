package main;

public class Offer {
    private final Store parent;
    private final double price;
    private final String date;
    private final String ean;
    private final Product product;

    public Offer (String ean, double price, String date, Product product, Store parent) {
        this.ean = ean;
        this.parent = parent;
        this.price = price;
        this.date = date;
        this.product = product;


    }

    public Store getParent (){
        return this.parent;
    }

    public String getEan(){
        return this.product.getEan();
    }

    public double getprice() {
        return this.price;
    }

    public String getdate(){
        return this.date;
    }

    public Product getProduct() {
        return product;
    }


}
