package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import main.Offer;
import main.Product;
import main.ShoppingList;
import main.ShoppingListEntry;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShoppingListController {

    private record Row(Node node, Updatable updater) {}

    @FXML
    ListView<Node> productList;
    Map<String, Row> entries = new HashMap<>();

    @FXML
    private void onBackButtonClick(){
        SceneManager.switchTo("StoresScreen.fxml");
    }

    public void setShoppingList(ShoppingList list) {
        for (ShoppingListEntry entry : list.getEntries().keySet()) {
            entries.computeIfAbsent(entry.getProduct().getEan(), ean -> createRow(entry));
        }

        productList.getItems().setAll(entries.values().stream().map(Row::node).toList());
        entries.values().forEach(row -> row.updater().update());
    }

    private Row createRow(ShoppingListEntry entry) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ShoppingListRow.fxml"));

        try {
            Parent offerCard = loader.load();
            ShoppingListRowController controller = loader.getController();
            offerCard.setCache(true);
            offerCard.setCacheHint(javafx.scene.CacheHint.SPEED);
            controller.setEntry(entry);
            return new Row(offerCard, controller);
        } catch (IOException e) {
            System.out.println(e);
        }

        return null;
    }



}
