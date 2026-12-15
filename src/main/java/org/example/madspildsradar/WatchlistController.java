package org.example.madspildsradar;

import com.gluonhq.charm.glisten.control.Icon;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import main.Product;
import main.ShoppingList;
import main.ShoppingListEntry;
import main.WatchList;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class WatchlistController {


    @FXML public Icon backButton;
    @FXML public Label titleLabel;
    @FXML ListView<Node> productList;
    @FXML private Label emptyLabel;

    private final Map<String, Row> entries = new HashMap<>();

    // Runs every time the shopping list opens
    public void setWatchList(WatchList list) {
        Set<String> currentEans = new HashSet<>();
        /*
        Loop through every entry in the shoppinglist, and create a row for each entry.
        Rows are cached and re-used when building rows later.
         */
        for (Product product : list.getEntries().values()) {
            String ean = product.getEan();
            currentEans.add(ean);
            entries.computeIfAbsent(ean, e -> createRow(product));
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
    }


    private Row createRow(Product product) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("WatchListRow.fxml"));
        try {
            Parent row = loader.load();
            WatchlistRowController controller = loader.getController();
            controller.setProduct(product);
            controller.setOnRemove(()-> { this.removeRow(product.getEan()); });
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
    }


    public void onBackButtonClick(MouseEvent mouseEvent) {
        SceneManager.switchTo("StoresScreen.fxml");
    }
}
