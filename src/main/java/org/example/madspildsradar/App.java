package org.example.madspildsradar;

import com.gluonhq.charm.glisten.control.Icon;
import com.gluonhq.charm.glisten.visual.Swatch;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import main.ShoppingList;
import main.User;
import main.WasteRadar;

import java.io.IOException;
import java.net.URL;

public class App extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    public static Stage stage;

    public static WasteRadar wasteRadar;
    public static User user;
    public static ShoppingList shoppingList;
    public static Image DEFAULT_IMAGE = new Image("https://github.com/Studiegruppe-B/MadspildsRadar/blob/development/data/No_Image.png?raw=true", 80, 80, true, true ,true);
    public static String NULL_IMAGE_URL = "https://digitalassets.sallinggroup.com/image/upload/e_trim/c_limit,e_sharpen:80,f_auto,q_auto,w_400,h_400/image";


    @Override
    public void start(Stage stage) throws IOException {
        App.stage = stage;
        App.wasteRadar = new WasteRadar();
        App.user = wasteRadar.getUser();
        App.shoppingList = user.getShoppingList();
        App.wasteRadar.load();
        FXMLLoader loader = new FXMLLoader(App.class.getResource("StartScreen.fxml"));
        Scene scene = new Scene(loader.load());

        // Gluon controls (Icon, BottomNavigation, ...) are styled by Glisten's
        // stylesheet, which also loads the Material Design icon font. In a Gluon
        // Mobile app AppManager adds it; in plain JavaFX we add it ourselves.
        scene.getStylesheets().add(glistenStylesheet());
        Swatch.GREEN.assignTo(scene);

        stage.setTitle("MadspildsRadar");
        stage.setScene(scene);
        stage.show();
    }

    // glisten.css sits in a package of Glisten's module that isn't open to us, so
    // Icon.class.getResource("glisten.css") returns null. Point at the file inside
    // Glisten's jar instead; its relative font URLs then resolve from the same jar.
    private static String glistenStylesheet() {
        URL glistenJar = Icon.class.getProtectionDomain().getCodeSource().getLocation();
        return "jar:" + glistenJar.toExternalForm() + "!/com/gluonhq/charm/glisten/control/glisten.css";
    }
}
