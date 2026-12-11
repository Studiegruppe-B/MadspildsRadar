package org.example.madspildsradar;

import javafx.fxml.FXML;

public class ShoppingListController {

    @FXML
    private void onHomeButtonClick(){
        SceneManager.switchTo("StoreOffers.fxml");
    }
}
