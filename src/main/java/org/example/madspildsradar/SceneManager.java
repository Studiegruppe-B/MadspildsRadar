package org.example.madspildsradar;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

public class SceneManager {

    private record LoadedScreen(Parent root, Object controller) {}

    private static final Map<String, LoadedScreen> screens = new HashMap<>();

    public static <T> T switchTo(String FXMLFile) {
        return switchTo(FXMLFile, (r) -> {});
    }

    public static <T> T switchTo(String FXMLFile, Consumer<T> setup){
            LoadedScreen screen = screens.computeIfAbsent(FXMLFile, SceneManager::load);
            T controller = (T) screen.controller();
            setup.accept(controller);
            App.stage.getScene().setRoot(screen.root);
            return controller;
    }

    private static LoadedScreen load(String FXMLFile) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(FXMLFile));
            Parent root = loader.load();
            if (loader.getController() == null) {
                throw new IllegalStateException(FXMLFile + "has no controller");
            }
            return new LoadedScreen(root, loader.getController());
        } catch (IOException e) {
            throw new UncheckedIOException("Couldn't load file " + FXMLFile, e);
        }
    }

    public static void showMessage(String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, text);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
