package org.example.madspildsradar;

import com.gluonhq.charm.glisten.control.Icon;
import com.gluonhq.charm.glisten.visual.Swatch;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import main.ShoppingList;
import main.ShoppingListEntry;
import main.User;
import main.WasteRadar;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class App extends Application {

    private final static String APPLICATION_TITLE = "WasteRadar";

    public static Stage stage;

    public static WasteRadar wasteRadar;
    public static User user;
    public static ShoppingList shoppingList;
    public static Image DEFAULT_IMAGE = new Image("https://github.com/Studiegruppe-B/MadspildsRadar/blob/development/data/No_Image.png?raw=true", 80, 80, true, true ,true);
    public static String NULL_IMAGE_URL = "https://digitalassets.sallinggroup.com/image/upload/e_trim/c_limit,e_sharpen:80,f_auto,q_auto,w_400,h_400/image";

    public static Map<String, Image> imageCache = new HashMap<>();


    @Override
    public void start(Stage stage) throws IOException {
        App.stage = stage;
        App.wasteRadar = new WasteRadar();
        App.wasteRadar.load(); //skal stå her, så shoppinglisten indlæses før den tildeles
        App.user = wasteRadar.getUser();
        App.shoppingList = user.getShoppingList(); //skal så stå efter load()
        /*App.wasteRadar.getUser().getShoppingList().add(new ShoppingListEntry(wasteRadar.getProductCatalog().getByEan("5712878608664")));*/
        FXMLLoader loader = new FXMLLoader(App.class.getResource("StartScreen.fxml"));
        Scene scene = new Scene(loader.load());

        scene.getStylesheets().add(glistenStylesheet());
        Swatch.GREEN.assignTo(scene);

        stage.setTitle(APPLICATION_TITLE);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    //JavaFX kalder automatisk stop når appen lukkes
    @Override
    public void stop() {
        if (shoppingList != null) {
            wasteRadar.getDataRepository().saveShoppingList(shoppingList);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static String glistenStylesheet() {
        URL glistenJar = Icon.class.getProtectionDomain().getCodeSource().getLocation();
        return "jar:" + glistenJar.toExternalForm() + "!/com/gluonhq/charm/glisten/control/glisten.css";
    }
}
