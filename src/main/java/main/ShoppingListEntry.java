package main;

import java.util.Date;

public class ShoppingListEntry {
    private Product product;
    private String date;

    public ShoppingListEntry(Product product){
        this.product = product;
        this.date = new Date().toString();
    }

    public Product getProduct() {
        return this.product;
    }

    public String getDate(){
        return this.date;
    }



    @Override
    public boolean equals(Object o) {
        return o instanceof ShoppingListEntry other && product.equals(other.product);
    }

    @Override
    public int hashCode() { // ShoppingListEntry hashCode, stays the same, if it has the same product.
        return product.hashCode();
    }

    @Override
    public String toString(){
        return getProduct().getImageUrl()+ getProduct().getDescription();
    }
}
