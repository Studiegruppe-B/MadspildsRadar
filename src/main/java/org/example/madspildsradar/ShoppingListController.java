package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.FlowPane;
import main.Product;
import main.ShoppingListEntry;


import java.io.IOException;

public class ShoppingListController {

    @FXML
    private void onHomeButtonClick(){
        SceneManager.switchTo("HomeScreen.fxml");
    }

    @FXML
    private FlowPane shoppinglistFlowPane;

    @FXML
    public void initialize() {
        for (ShoppingListEntry sle : App.wasteRadar.getUser().getShoppingList().getEntries().keySet()) {
                shoppinglistFlowPane.getChildren().add(createCard(sle.getProduct()));

        }
    }


    public Parent createCard(Product p) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ProductButton.fxml"));

        try {
            Parent offerCard = loader.load();
            ProductButtonController controller = loader.getController();
            offerCard.setCache(true);
            offerCard.setCacheHint(javafx.scene.CacheHint.SPEED);
            controller.setProduct(p);
            return offerCard;
        } catch (IOException e) {
            System.out.println(e);
        }
        return null;
    }
}

