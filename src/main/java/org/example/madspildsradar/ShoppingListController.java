package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import main.Product;
import main.ShoppingListEntry;

import java.util.List;

public class ShoppingListController {

    @FXML
    ListView<ShoppingListEntry> productList;
    @FXML
    TextField productDescription;
    @FXML
    TextField ImageUrl;

    @FXML
    private void onHomeButtonClick(){
        SceneManager.switchTo("StoreOffers.fxml");
    }

    @FXML
    public void initialize(){
        for(ShoppingListEntry sle : App.wasteRadar.getUser().getShoppingList().getEntries().keySet()){
            productList.getItems().add(sle);
        }
    }



}
