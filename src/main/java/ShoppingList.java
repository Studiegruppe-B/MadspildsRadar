import java.util.ArrayList;
import java.util.List;

public class ShoppingList {
    private List<ShoppingListEntry> entries = new ArrayList<>();

    public void add(ShoppingListEntry entry) {
        if (!this.contains(entry.getEAN())) {
            this.entries.add(entry);
        }
    }

    public void remove(ShoppingListEntry entry) {
        this.entries.removeIf(e -> e.getEAN().equals(entry.getEAN()));
    }

    private boolean contains(String EAN){
        for (ShoppingListEntry entry : entries ){
            if (entry.getEAN().equals(EAN)){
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
