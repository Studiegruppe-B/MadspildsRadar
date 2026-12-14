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

    public boolean remove(ShoppingListEntry entry) {
        Integer newCount = entries.computeIfPresent(entry,
                (e, count) -> count > 1 ? count - 1 : null);

        if (newCount == null) {
            byEan.remove(entry.getProduct().getEan());
            return false;
        }
        return true;
    }



    public int count(String ean) {
        return contains(ean) ? entries.get(byEan.get(ean)) : 0;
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
