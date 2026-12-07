package main;

public class ShoppingListEntry {
    private Product product;
    private String date;

    public ShoppingListEntry(Product product){
        this.product = product;
        this.date = date;
    }

    public Product getProduct() {
        return this.product;
    }

    public String getdate(){
        return this.date;
    }

    @Override
    public int hashCode() { // ShoppingListEntry hashCode, stays the same, if it has the same product.
        return product.hashCode();
    }
}
