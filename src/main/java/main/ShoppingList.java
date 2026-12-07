package main;

import java.util.HashMap;
import java.util.Map;

public class ShoppingList {
    private final Map<ShoppingListEntry, Integer> entries = new HashMap<>();

    public void add(ShoppingListEntry entry) {
        entries.merge(entry, 1, Integer::sum);
    }

    public void remove(ShoppingListEntry entry) {
        if (entries.get(entry) > 1) {
            entries.merge(entry, -1, Integer::sum);
        } else {
            entries.remove(entry);
        }
    }

    private boolean contains(Product product){
        for (ShoppingListEntry entry : entries.keySet() ){
            if (entry.getProduct().getEan().equals(product.getEan())){
                return true;
            }
        }
        return false;
    }

    private void clear() {
        this.entries.clear();
    }

    public Map<ShoppingListEntry, Integer> getEntries() {
        return this.entries;
    }



}
