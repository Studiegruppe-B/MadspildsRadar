package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

public class StartScreenController {

    @FXML private ComboBox textField;

    public void onContinueButtonClick(){
        if (setUserZip()){
            App.wasteRadar.load();
            SceneManager.switchTo("StoresScreen.fxml");
        }
    }

    public boolean setUserZip(){
        try {
            App.user.setZip(Integer.parseInt(textField.getEditor().getText()));
            return true;
        }catch (NumberFormatException e){
            System.out.println(e + "UserZip: Enter a number");
        }
        return false;
    }
}
