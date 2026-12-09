package main;

public class Offer {

    private final String ean;
    private final double price;
    private final double originalPrice;
    private final String endTime;
    private final int stock;

    private final Store store;
    private final Product product;

    public Offer (String ean, double price, double originalPrice, int stock, String endTime, Product product, Store store) {
        this.ean = ean;

        this.price = price;
        this.originalPrice = originalPrice;
        this.stock = stock;
        this.endTime = endTime;

        this.product = product;
        this.store = store;
    }

    public Store getStore (){
        return this.store;
    }

    public String getEan(){
        return this.ean;
    }

    public double getprice() {
        return this.price;
    }

    public String getEndTime(){
        return this.endTime;
    }

    public double getPrice() {
        return price;
    }

    public double getOriginalPrice() {
        return originalPrice;
    }

    public int getStock() {
        return stock;
    }

    public Product getProduct() {
        return product;
    }


}
