package org.example.madspildsradar;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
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
        for (Store store :App.wasteRadar.getStores().values()) {
            for (Offer o : store.getOffers()) {
                offerFlowPane.getChildren().add(createCard(o));
                System.out.println(o.getProduct().getImageUrl());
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
        SceneManager.switchTo("ProductScreen.fxml");
    }

    public VBox createCard(Offer o) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(10));

        String imageUrl = o.getProduct().getImageUrl();
        if (imageUrl.equals("null")){
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSGIPsaM2kE0VHTFdEAdWEut7ssmNHGXJpz_2cNxCISBg&s=10";
        }


        card.getChildren().addAll(
                new ImageView(new Image(imageUrl, 80, 80, true, true, true)),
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
