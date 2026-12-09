package org.example.madspildsradar;

import com.gluonhq.charm.glisten.control.Icon;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import org.controlsfx.control.GridView;

import java.io.IOException;

public class MainController {


    @FXML
    private Button savedButton;

    @FXML
    private Icon settingsButton;

    @FXML
    private Icon exitButton;

    @FXML
    private GridView<String> gridView;

    public void switchTo(String FXMLFile){
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(FXMLFile));
            Parent root = loader.load();
            App.stage.getScene().setRoot(root);
        } catch (IOException e){
            System.out.println(e + "Couldn't load FXML File");
        }
    }

    public void onContinueButtonClick() {
        switchTo("HomeScreen.fxml");
    }

    @FXML
    private void onShoppingListButtonClick(){
        switchTo("ShoppingListScreen.fxml");
    }
    @FXML
    private void onSettingsButtonClick() {
        switchTo("SettingsScreen.fxml");
    }
    @FXML
    private void onHomeScreenButtonClick(){
        switchTo("HomeScreen.fxml");
    }
    @FXML
    private void onProductButtonClick(){
        switchTo("ProductScreen.fxml");
    }


    public void initialize(){
        FlowPane productList;
    }


    private void showMessage(String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, text);
        alert.setHeaderText(null);
        alert.showAndWait();
    }




    @FXML
    private void onSavedButtonClick() {
        showMessage("Saved not made yet");
    }

    @FXML
    private void onExitButtonClick() {
        Platform.exit();
    }
}
