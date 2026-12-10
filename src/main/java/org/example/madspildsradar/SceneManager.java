package org.example.madspildsradar;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

public class SceneManager {

    public static <T> T switchTo(String FXMLFile){
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(FXMLFile));
            Parent root = loader.load();
            App.stage.getScene().setRoot(root);
            return Objects.requireNonNull(loader.getController(), " has no fx:controller");
        } catch (IOException e){
            throw new UncheckedIOException("Couldn't load FXML file" + FXMLFile, e);
        }
    }

    public static <T> void switchTo(String FXMLFile, Consumer<T> controller){
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(FXMLFile));
            Parent root = loader.load();
            controller.accept(loader.getController());
            App.stage.getScene().setRoot(root);
        } catch (IOException e){
            throw new UncheckedIOException("Couldn't load FXML file" + FXMLFile, e);
        }
    }

    public static void showMessage(String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, text);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
