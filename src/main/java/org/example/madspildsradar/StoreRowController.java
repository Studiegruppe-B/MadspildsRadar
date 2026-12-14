package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import main.Store;

public class StoreRowController {

    private Store store;

    @FXML Label storeNameLabel;
    @FXML Label addressLabel;
    @FXML Tooltip infoTooltip;

    public void setStore(Store store) {
        this.store = store;
        storeNameLabel.setText(store.getName());
        addressLabel.setText(store.getAddress());
        infoTooltip.setText("Offers: " + store.getOffers().size());
    }

    @FXML void onInfoEnter() {
        System.out.println("test");
    }

    @FXML void onInfoExit() {
        System.out.println("test2");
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
