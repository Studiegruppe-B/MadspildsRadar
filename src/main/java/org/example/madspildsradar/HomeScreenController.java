package org.example.madspildsradar;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import main.Offer;
import main.Store;

import java.io.IOException;

public class HomeScreenController {

    @FXML
    private FlowPane offerFlowPane;

    @FXML
    public void initialize() {
        for (Store store :App.wasteRadar.getStores().values()) {
            for (Offer o : store.getOffers()) {
                offerFlowPane.getChildren().add(createCard(o));
            }
        }
    }

    @FXML
    private void onShoppingListButtonClick(){
        SceneManager.switchTo("ShoppingListScreen.fxml");
    }

    @FXML
    private void onSettingsButtonClick() {
        SceneManager.switchTo("SettingsScreen.fxml");
    }

    @FXML
    private void onProductButtonClick(){
        OfferScreenController controller = SceneManager.switchTo("OfferScreen.fxml");
    }

    @FXML
    private void onStoresButtonClick(){
        SceneManager.switchTo("StoreScreen.fxml");
    }

    public Parent createCard(Offer o) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("OfferButton.fxml"));

        try {
            Parent offerCard = loader.load();
            OfferButtonController controller = loader.getController();
            offerCard.setCache(true);
            offerCard.setCacheHint(javafx.scene.CacheHint.SPEED);
            controller.setOffer(o);
            return offerCard;
        } catch (IOException e) {
            System.out.println(e);
        }

        return null;
    }






    @FXML
    private void onExitButtonClick() {
        Platform.exit();
    }
}
