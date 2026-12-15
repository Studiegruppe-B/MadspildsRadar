package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import main.WasteRadar;

public class SettingsController {


    public ComboBox settingsTextField;

    @FXML
    public void onHomeButtonClick(){
        SceneManager.switchTo("StoresScreen.fxml");
    }

    public void onSaveButtonClick(){
        setUserZip();
    }


    public void setUserZip(){
        try {
            App.user.setZip(Integer.parseInt(settingsTextField.getEditor().getText()));
            App.wasteRadar.load();
        } catch (NumberFormatException e){
            System.out.println(e+ "Invalid input");
        }
    }
}
