package main;

public class User {
    private int zip;
    private ShoppingList shoppingList;

    public User(int zip){
        this.zip = zip;
        this.shoppingList = new ShoppingList();
    }

    public void saveProduct(Product product){
        shoppingList.add(new ShoppingListEntry(product));
    }

    public void unsaveProduct(Product product){
        shoppingList.remove(new ShoppingListEntry(product));
    }

    public ShoppingList getShoppingList(){
        return this.shoppingList;
    }

    public void setShoppingList(ShoppingList shoppingList){
        this.shoppingList = shoppingList;
    }

    public int getZip() {
        return zip;
    }

    public void setZip(int zip){
        this.zip = zip;
    }
}
