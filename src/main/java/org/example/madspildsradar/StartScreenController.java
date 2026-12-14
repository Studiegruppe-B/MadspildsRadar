package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import main.User;


public class StartScreenController {

    @FXML private ComboBox textField;

    public void onContinueButtonClick(){
        setUserZip();
        App.wasteRadar.load();
        SceneManager.switchTo("StoresScreen.fxml");
    }

    public void setUserZip(){
        try {
            App.user.setZip(Integer.parseInt(textField.getEditor().getText()));
        } catch (NumberFormatException e){
            System.out.println(e+ "Invalid input");
        }
    }
}
