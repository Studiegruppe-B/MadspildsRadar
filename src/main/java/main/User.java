package main;

import java.util.List;

public class User {
    private int zip;
    private ShoppingList shoppingList;

    public User(int zip){
        this.zip = zip;
        this.shoppingList = new ShoppingList();
    }

    public User(int zip, List<Product> products){
        this(zip);
        for (Product p : products){
            this.saveProduct(p);
        }
    }

    public void saveProduct(Product product){
        ShoppingListEntry entry = new ShoppingListEntry(
                product.getEan(), product.getParent().getId(),
                product.getDate()
        );
        shoppingList.add(entry);
    }

    public void unsaveProduct(Product product){
        ShoppingListEntry entry = new ShoppingListEntry(
                product.getEan(), product.getParent().getId(),
                product.getDate()
        );
        shoppingList.remove(entry);
    }

    public ShoppingList getShoppingList(){
        return this.shoppingList;
    }

    public void setZip(int zip){
        this.zip = zip;
    }
}
