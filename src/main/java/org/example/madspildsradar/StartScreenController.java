package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

public class StartScreenController {

    @FXML private ComboBox textField;

    public void onContinueButtonClick(){
        setUserZip();
        SceneManager.switchTo("StoresScreen.fxml");
    }

    public void setUserZip(){
        try {
            App.user.setZip(Integer.parseInt(textField.getEditor().getText()));
            App.wasteRadar.load();
        } catch (NumberFormatException e){
            System.out.println(e+ "Invalid input");
        }
    }
}
