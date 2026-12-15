package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import main.Store;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;

public class StoreScreenController {

    @FXML
    private VBox storeList;

    @FXML
    public void initialize() {
        List<Store> stores = App.wasteRadar.getStores().values().stream()
                .sorted(Comparator.comparing(Store::getName))
                .toList();

        for (Store store : stores) {
            Parent row = createRow(store);
            if (row != null) {
                storeList.getChildren().add(row);
            }
        }
    }

    private Parent createRow(Store store) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("StoreRow.fxml"));
        try {
            Parent row = loader.load();
            StoreRowController controller = loader.getController();
            controller.setStore(store);
            return row;
        } catch (IOException e) {
            System.out.println(e);
            return null;
        }
    }

    @FXML
    private void onHomeButtonClick() {
        SceneManager.switchTo("StoresScreen.fxml");
    }

    @FXML
    private void onShoppingListButtonClick() {
        SceneManager.<ShoppingListController>switchTo("ShoppingListScreen.fxml", controller -> {
            controller.setShoppingList(App.user.getShoppingList());
        });
    }

    @FXML
    private void onSettingsButtonClick() {
        SceneManager.switchTo("SettingsScreen.fxml");
    }

    public void onWatchListButtonClick(MouseEvent mouseEvent) {
        SceneManager.<WatchlistController>switchTo("WatchListScreen.fxml", controller -> {
            controller.setWatchList(App.user.getWatchList());
        });
    }
}
