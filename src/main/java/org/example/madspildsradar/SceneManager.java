package org.example.madspildsradar;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;

import java.io.IOException;

public class SceneManager {

    public static void switchTo(String FXMLFile){
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(FXMLFile));
            Parent root = loader.load();
            App.stage.getScene().setRoot(root);
        } catch (IOException e){
            System.out.println(e + "Couldn't load FXML File");
        }
    }


    public static void showMessage(String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, text);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
