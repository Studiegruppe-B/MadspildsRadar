package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import main.Offer;
import main.PriceObservation;

import java.util.List;

public class ProductScreenController {

    Offer offer;

    @FXML private ListView<PriceObservation> priceHistoryList;

    @FXML
    public void initialize() {

    }

    public void onBackButtonClick(){
        SceneManager.switchTo("HomeScreen.fxml");
    }

    public void onRemoveButtonClick(){
        // remove product from shoppingList

    }

    public void onAddButtonClick(){
        // Add product to ShoppingList

    }

    public void showPriceHistory(List<PriceObservation> observations){
        priceHistoryList.getItems().setAll(observations);
    }

}
