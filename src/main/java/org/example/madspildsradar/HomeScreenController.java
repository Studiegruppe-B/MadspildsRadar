package org.example.madspildsradar;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import main.Offer;

import java.util.Map;

public class HomeScreenController {

    public FlowPane offerFlowPane;

    @FXML
    public void initialize(Map<String, Offer> offers) {
        for (Offer o : offers.values()) {
            offerFlowPane.getChildren().add(createCard(o));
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
        SceneManager.switchTo("ProductScreen.fxml");
    }

    public VBox createCard(Offer o) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(10));
        card.getChildren().addAll(
                new Label(o.getProduct().getImageUrl()),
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
