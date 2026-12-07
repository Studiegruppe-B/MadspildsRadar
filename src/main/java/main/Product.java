package main;

public class Product {


    private final String ean;
    private final String describtion;
    private final double originalPrice;
    private final String imageUrl;
    private final PriceHistory priceHistory;


    public Product(Store PARENT,String ean, String describtion, double originalPrice, String imageUrl,
                   PriceHistory priseHistory) {

        this.ean = ean;
        this.describtion = describtion;
        this.originalPrice = originalPrice;
        this.imageUrl = imageUrl;
        this.priceHistory = priseHistory;

    }

    public String getEan(){
        return this.ean;
    }

    public String getdescribtion(){
        return this.describtion;
    }

    public  double getoriginalPrice(){
        return this.originalPrice;
    }

    public String getimageUrl() {
        return this.imageUrl;
    }

}
