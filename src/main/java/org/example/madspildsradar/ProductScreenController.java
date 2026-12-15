package org.example.madspildsradar;

import com.gluonhq.charm.glisten.control.Icon;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import main.Offer;
import main.PriceObservation;
import main.Product;
import main.ShoppingListEntry;

import java.util.List;

public class ProductScreenController {

    private int clickCount = 0;

    Product product;
    Image image;

    @FXML private Icon addButton;
    @FXML private Tooltip cartTooltip;
    @FXML private Icon removeButton;
    @FXML private Tooltip removeTooltip;

    @FXML private ListView<PriceObservation> priceHistoryList;
    @FXML private ImageView productImage;

    @FXML private Label productDescriptionLabel;
    @FXML private Label inCartLabel;
    @FXML private Label latestPriceLabel;

    public void setProduct(Product product) {
        this.product = product;

        String productDescription = product.getDescription();
        String inCart = Integer.toString(App.user.getShoppingList().count(product.getEan()));
        String imageUrl = product.getImageUrl();
        String latestPrice = Double.toString(product.getPriceHistory().getLastet().getPrice());

        if (imageUrl.equals("null") || imageUrl.equals(App.NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 480, 480, true, true, true);
        }

        productImage.setImage(image);
        productDescriptionLabel.setText(productDescription);
        latestPriceLabel.setText(latestPrice);
        inCartLabel.setText(inCart);

        showPriceHistory(product.getPriceHistory().getObservations());
    }

    private void updateCart() {
        inCartLabel.setText(Integer.toString(App.user.getShoppingList().count(product.getEan())));
    }

    public void onBackButtonClick(){
        SceneManager.switchTo("WatchListScreen.fxml");
    }

    public void onRemoveButtonClick(MouseEvent event) {
        App.user.getShoppingList().remove(new ShoppingListEntry(product));
        updateCart();

        clickCount++;
        removeTooltip.setText("Removed from cart x" + clickCount);
        removeTooltip.show(removeButton, event.getScreenX() + 10, event.getScreenY() + 10);
    }

    public void onAddButtonClick(MouseEvent event) {
        App.user.getShoppingList().add(new ShoppingListEntry(product));
        updateCart();

        clickCount++;
        cartTooltip.setText("Added to cart x" + clickCount);
        cartTooltip.show(addButton, event.getScreenX() + 10, event.getScreenY() + 10);
    }

    public void showPriceHistory(List<PriceObservation> observations){
        priceHistoryList.getItems().setAll(observations);
    }



    public void onCartExit() {
        clickCount = 0;
        cartTooltip.hide();
        cartTooltip.setText("Add to cart");
    }

    public void onRemoveExit() {
        clickCount = 0;
        removeTooltip.hide();
        removeTooltip.setText("Remove from cart");
    }
}
