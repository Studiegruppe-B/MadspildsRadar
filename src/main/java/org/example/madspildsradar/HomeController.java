package org.example.madspildsradar;

import com.gluonhq.charm.glisten.control.Icon;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import org.controlsfx.control.GridView;

public class HomeController {

    @FXML
    private Button savedButton;

    @FXML
    private Icon settingsButton;

    @FXML
    private Icon exitButton;

    @FXML
    private GridView<String> gridView;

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
}
