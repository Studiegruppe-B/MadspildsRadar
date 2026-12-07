package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainController {

    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        new SallingClient().saveFoodWaste();
        welcomeText.setText("Hillerød data hentet!");
    }
}