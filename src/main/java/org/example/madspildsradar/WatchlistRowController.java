package org.example.madspildsradar;

import com.gluonhq.charm.glisten.control.Icon;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import main.PriceHistory;
import main.PriceObservation;
import main.Product;

import java.util.List;

public class WatchlistRowController implements Updatable {



    @FXML ImageView productImage;
    @FXML Label productNameLabel;
    @FXML Label productLatestPrice;
    @FXML public Label onOfferChip;
    @FXML public Label priceChangeLabel;
    @FXML public Label lastSeenLabel;
    @FXML public Icon unwatchButton;

    public Runnable onRemove = () -> {}; // Runs when the product doesn't exist in the ShoppingList anymore.
    private Product product;

    @Override
    public void update() {
        showPrices();
        showOnOffer();
    }

    private void showPrices() {
        PriceHistory history = product.getPriceHistory();
        PriceObservation latest = history.getLatest();
        PriceObservation previous = history.getPrevious();

        priceChangeLabel.getStyleClass().removeAll("up", "down");
        priceChangeLabel.setText("");

        if (latest == null) {
            productLatestPrice.setText("No price yet");
            lastSeenLabel.setText("");
            return;
        }

        productLatestPrice.setText(Double.toString(latest.getPrice()));
        lastSeenLabel.setText(latest.getStoreName() + " . " + latest.getObservedAt());

        if(previous == null || previous.getPrice() == latest.getPrice()) {
            return;
        }

        double difference = latest.getPrice() - previous.getPrice();
        String arrow = difference < 0 ? "▼" : "▲";
        priceChangeLabel.setText(arrow + " " + Math.abs(difference));
        priceChangeLabel.getStyleClass().add(difference < 0 ? "down" : "up");
    }

    private void showOnOffer() {
        boolean onOffer = App.wasteRadar.isOnOffer(product);
        onOfferChip.setVisible(onOffer);
        onOfferChip.setManaged(onOffer);
    }

    public void setOnRemove(Runnable onEmpty) {
        this.onRemove = onEmpty;
    }

    public void setProduct(Product product) {
        this.product = product;
        String imageUrl = product.getImageUrl();

        Image image;
        if (imageUrl.equals("null") || imageUrl.equals(App.NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 50, 50, true, true, true);
        }

        this.productImage.setImage(image);
        this.productNameLabel.setText(product.getDescription());
    }


    public void onProductViewClick(MouseEvent mouseEvent) {
        SceneManager.<ProductScreenController>switchTo("ProductScreen.fxml", controller -> {
            controller.setProduct(this.product);
        });
    }

    public void onRemoveClick(MouseEvent event) {

    }
}
