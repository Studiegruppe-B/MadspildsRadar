package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import main.Store;

public class StoreRowController {

    private Store store;

    @FXML Label storeNameLabel;

    public void setStore(Store store) {
        this.store = store;
        storeNameLabel.setText(store.getName());
    }

    @FXML
    private void onStoreInfoClick() {
        // til hvis man vil have knapperne til at virke i fremtiden
    }

    @FXML
    private void onStoreOffersClick() {
        SceneManager.<StoreOffersController>switchTo("StoreOffers.fxml", controller -> {
            controller.setStore(store);
        });
    }
}
