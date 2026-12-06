public class Product {

    private final Store PARENT;
    private final String EAN;
    private final String DESCRIPTION;
    private final double ORIGINAL_PRICE;
    private final double PRICE;
    private final double DISCOUNT;
    private final String IMAGE_URL;
    private final String date;
    public Product(Store PARENT,String EAN, String DESCRIPTION, double ORIGINAL_PRICE,
                   double PRICE, double DISCOUNT, String IMAGE_URL, String date) {
        this.PARENT = PARENT;
        this.EAN = EAN;
        this.DESCRIPTION = DESCRIPTION;
        this.ORIGINAL_PRICE = ORIGINAL_PRICE;
        this.PRICE = PRICE;
        this.DISCOUNT = DISCOUNT;
        this.IMAGE_URL = IMAGE_URL;
        this.date = date;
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

    public double getPRICE(){
        return this.PRICE;
    }

    public double getDISCOUNT() {
        return this.DISCOUNT;
    }

    public String getIMAGE_URL() {
        return this.IMAGE_URL;
    }

    public Store getPARENT() {
        return this.PARENT;
    }

    //date er ikke i denne klasse på diagrammet, men har tilføjet den, da ShippingListEntry kræver den
    //get metoden bruges i User
    public String getDate() {
        return date;
    }
}
