package main;

public class Product {


    private final String ean;
    private final String description;
    private final String imageUrl;
    private PriceHistory priceHistory;


    public Product(String ean, String description, String imageUrl) {
        this.ean = ean;
        this.description = description;
        this.imageUrl = imageUrl;
        priceHistory = new PriceHistory();
    }

    public Product(String ean, String description, String imageUrl, PriceHistory priceHistory) {
        this(ean, description, imageUrl);
        this.priceHistory = priceHistory;
    }

    public String getEan(){
        return this.ean;
    }

    public String getDescription(){
        return this.description;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public PriceHistory getPriceHistory() {
        return priceHistory;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Product other && ean.equals(other.ean);
    }

    @Override
    public int hashCode() {
        return ean.hashCode();
    }

    @Override
    public String toString() {
        return description + " (" + ean + ")";
    }
}
