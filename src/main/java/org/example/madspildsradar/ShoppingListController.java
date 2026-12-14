package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.ListView;
import main.ShoppingList;
import main.ShoppingListEntry;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javafx.scene.control.Label;

public class ShoppingListController {

    private record Row(Node node, Updatable updater) {} // Create a row record to store both the node and the controller from createRow

    @FXML
    ListView<Node> productList;
    Map<String, Row> entries = new HashMap<>();

    @FXML
    private Label emptyLabel;

    // Runs every time the shopping list opens
    public void setShoppingList(ShoppingList list) {
        Set<String> currentEans = new HashSet<>();
        /*
        Loop through every entry in the shoppinglist, and create a row for each entry.
        Rows are cached and re-used when building rows later.
         */
        for (ShoppingListEntry entry : list.getEntries().keySet()) {
            String ean = entry.getProduct().getEan();
            currentEans.add(ean);
            entries.computeIfAbsent(ean, e -> createRow(entry));
        }

        // Clear rows that no longer has an entry.
        entries.keySet().retainAll(currentEans);

        // Use a data stream to get all nodes as a list, then insert them into the ListView.
        productList.getItems().setAll(entries.values().stream().map(Row::node).toList());

        /*
         Every time the shoppinglist opens, it goes through each row, and runs each rows update method.
         This makes it so you can update certain fields inside a row, while still keeping the rest cached.
         */
        entries.values().forEach(row -> row.updater().update());

        checkIfEmpty();
    }

    @FXML
    private void onBackButtonClick(){
        SceneManager.switchTo("StoresScreen.fxml");
    }

    private Row createRow(ShoppingListEntry entry) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ShoppingListRow.fxml"));
        try {
            Parent row = loader.load();
            ShoppingListRowController controller = loader.getController();
            controller.setEntry(entry);
            controller.setOnEmpty(()-> { this.removeRow(entry.getProduct().getEan()); });
            return new Row(row, controller); // return both node, and controller
        } catch (IOException e) {
            throw new UncheckedIOException("Could not load ShoppingListRow.fxml", e);
        }
    }

    private void removeRow(String ean) {
        Row row = entries.remove(ean);

        if (row != null) {
            productList.getItems().remove(row.node());
        }

        checkIfEmpty();
    }

    private void checkIfEmpty() {
        if (productList.getItems().isEmpty()) {
            emptyLabel.setVisible(true);
        } else {
            emptyLabel.setVisible(false);
        }
    }




}
