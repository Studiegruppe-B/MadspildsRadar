package org.example.madspildsradar;

import com.gluonhq.charm.glisten.control.Icon;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;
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
            App.getStage().setScene(new Scene(root, 335, 600));
        } catch (IOException e){
            System.out.println(e + "Couldn't load FXML File");
        }
    }

    @FXML
    private void onSavedButtonClick() {
        showMessage("Saved er ikke lavet endnu");
    }

    @FXML
    private void onSettingsButtonClick() {
        showMessage("Indstillinger er ikke lavet endnu");
    }

    @FXML
    private void onExitButtonClick() {
        Platform.exit();
    }

    private void showMessage(String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, text);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    public void onContinueButtonClick(ActionEvent actionEvent) {
        switchTo("HomeScreen.fxml");
    }

    public void onHelloButtonClick(){

    }
}
