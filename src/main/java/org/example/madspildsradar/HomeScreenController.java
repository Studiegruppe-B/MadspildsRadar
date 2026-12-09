package org.example.madspildsradar;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import main.Offer;
import main.Store;

public class HomeScreenController {

    @FXML
    private FlowPane offerFlowPane;

    @FXML
    public void initialize() {
        /*
        for (Store store :App.wasteRadar.getStores().values()) {
            for (Offer o : store.getOffers()) {
                offerFlowPane.getChildren().add(createCard(o));
            }
        }

         */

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
        SceneManager.switchTo("ProductScreen.fxml");
    }

    public VBox createCard(Offer o) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(10));
        String imageURL = "src/main/resources/No image Billede.jpg";
        card.getChildren().addAll(
                new ImageView(o.getProduct().getImageUrl()),
                new Label(o.getProduct().getDescription()),
                new Label(Double.toString(o.getprice()))
        );
        return card;
    }






    @FXML
    private void onExitButtonClick() {
        Platform.exit();
    }
}
