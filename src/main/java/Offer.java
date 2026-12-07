public class Offer {
    private final Store parent;
    private final String EAN;
    private final double PRICE;
    private final double DISCOUNT;
    private final String DATE;
    private Product product;

    public Offer (Store parent, String EAN, double PRICE, double DISCOUNT, String DATE, Product product){
        this.parent = parent;
        this.EAN = EAN;
        this.PRICE = PRICE;
        this.DISCOUNT = DISCOUNT;
        this.DATE = DATE;
        this.product = product;
    }

    public Store getParent (){
        return this.parent;
    }

    public String getEAN(){
        return this.EAN;
    }

    public double getPRICE() {
        return this.PRICE;
    }

    public double getDISCOUNT(){
        return this.DISCOUNT;
    }

    public String getDATE(){
        return this.DATE;
    }

    public Product getProduct() {
        return product;
    }


}
