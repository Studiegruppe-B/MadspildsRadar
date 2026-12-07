package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import util.SallingAPI;

public class MainController {

    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        new SallingAPI().saveFoodWaste(3400);
        welcomeText.setText("Hillerød data hentet!");
    }
}