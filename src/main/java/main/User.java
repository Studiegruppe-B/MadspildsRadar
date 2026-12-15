package main;

public class User {
    private int zip;
    private ShoppingList shoppingList;
    private WatchList watchList;

    public User(int zip){
        this.zip = zip;
        this.shoppingList = new ShoppingList();
        this.watchList = new WatchList();
    }

    public ShoppingList getShoppingList(){
        return this.shoppingList;
    }

    public WatchList getWatchList() {
        return this.watchList;
    }

    public void setShoppingList(ShoppingList shoppingList){
        this.shoppingList = shoppingList;
    }

    public void setWatchList(WatchList watchList) {
        this.watchList = watchList;
    }

    public int getZip() {
        return zip;
    }

    public void setZip(int zip){
        this.zip = zip;
    }
}
