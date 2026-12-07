public class Product {


    private final String EAN;
    private final String DESCRIPTION;
    private final double ORIGINAL_PRICE;
    private final String IMAGE_URL;
    private final PriceHistory priceHistory;


    public Product(Store PARENT,String EAN, String DESCRIPTION, double ORIGINAL_PRICE, String IMAGE_URL,
                   PriceHistory priseHistory) {

        this.EAN = EAN;
        this.DESCRIPTION = DESCRIPTION;
        this.ORIGINAL_PRICE = ORIGINAL_PRICE;
        this.IMAGE_URL = IMAGE_URL;
        this.priceHistory = priseHistory;

    }

    public String getEAN(){
        return this.EAN;
    }

    public String getDESCRIPTION(){
        return this.DESCRIPTION;
    }

    public  double getORIGINAL_PRICE(){
        return this.ORIGINAL_PRICE;
    }

    public String getIMAGE_URL() {
        return this.IMAGE_URL;
    }

}
