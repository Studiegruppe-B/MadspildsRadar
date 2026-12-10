package main;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ShoppingList {
    private final Map<ShoppingListEntry, Integer> entries = new HashMap<>();
    private final Map<String, ShoppingListEntry> byEan = new HashMap<>();

    public void add(ShoppingListEntry entry) {
        entries.merge(entry, 1, Integer::sum);
        byEan.put(entry.getProduct().getEan(), entry);
    }

    public void remove(ShoppingListEntry entry) {
        if (entries.get(entry) > 1) {
            entries.merge(entry, -1, Integer::sum);
        } else {
            entries.remove(entry);
            byEan.remove(entry.getProduct().getEan());
        }
    }

    public int count(String ean) {
        return contains(ean) ? entries.get(byEan.get(ean)) : 0;
    }

    public int count(ShoppingListEntry entry) {
        return contains(entry) ? entries.get(entry) : 0;
    }

    private boolean contains(ShoppingListEntry entry){
        return entries.containsKey(entry);
    }

    private boolean contains(String ean) {
        return byEan.containsKey(ean);
    }

    private void clear() {
        this.entries.clear();
    }

    public Map<ShoppingListEntry, Integer> getEntries() {
        return this.entries;
    }



}
