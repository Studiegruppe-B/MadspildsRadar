package main;

import java.util.List;

public class User {
    private String name;
    private int zip;
    private ShoppingList shoppingList;

    public User(String name, int zip){
        this.name = name;
        this.zip = zip;
        this.shoppingList = new ShoppingList();
    }

    public User(String name, int zip, List<Product> products){
        this(name,zip);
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
