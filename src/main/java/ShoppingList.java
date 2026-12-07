import java.util.ArrayList;
import java.util.List;

public class ShoppingList {
    private List<ShoppingListEntry> entries = new ArrayList<>();

    public void add(ShoppingListEntry entry) {
        if (!this.contains(entry.getEan())) {
            this.entries.add(entry);
        }
    }

    public void remove(ShoppingListEntry entry) {
        this.entries.removeIf(e -> e.getEan().equals(entry.getEan()));
    }

    private boolean contains(String EAN){
        for (ShoppingListEntry entry : entries ){
            if (entry.getEan().equals(EAN)){
                return true;
            }
        }
        return false;
    }

    private void clear() {
        this.entries.clear();
    }

    public List<ShoppingListEntry> getEntries() {
        return this.entries;
    }



}
