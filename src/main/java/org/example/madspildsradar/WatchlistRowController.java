package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import main.Product;
import main.Product;

public class WatchlistRowController implements Updatable {


    private Runnable onRemove = () -> {}; // Runs when the product doesn't exist in the ShoppingList anymore.

    Product product;

    @FXML ImageView productImage;
    @FXML Label productNameLabel;
    @FXML Label productLatestPrice;
    Image image;

    @Override
    public void update() {

    }

    public void setOnRemove(Runnable onEmpty) {
        this.onRemove = onEmpty;
    }

    public void setProduct(Product product) {
        this.product = product;
        String imageUrl = product.getImageUrl();

        if (imageUrl.equals("null") || imageUrl.equals(App.NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 120, 120, true, true, true);
        }

        this.productImage.setImage(image);
        this.productNameLabel.setText(product.getDescription());
        this.productLatestPrice.setText(Double.toString(product.getPriceHistory().getLastet().getPrice()));
    }


    public void onProductViewClick(MouseEvent mouseEvent) {
        SceneManager.<ProductScreenController>switchTo("ProductScreen.fxml", controller -> {
            controller.setProduct(this.product);
        });
    }
}
