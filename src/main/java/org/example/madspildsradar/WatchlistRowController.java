package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import main.Product;
import main.Product;

public class WatchlistRowController {


    private Runnable onEmpty = () -> {}; // Runs when the product doesn't exist in the ShoppingList anymore.

    Product product;

    @FXML
    ImageView productImage;
    @FXML
    Label inCartLabel;
    @FXML Label productNameLabel;

    @Override
    public void update() {
        updateLabel();
    }

    public void setOnEmpty(Runnable onEmpty) {
        this.onEmpty = onEmpty;
    }

    public void setProduct(Product product) {
        this.product = product;
        String imageUrl = Product.getImageUrl();
        Image image;

        if (imageUrl.equals("null") || imageUrl.equals(App.NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 50, 50, true, true, true);
        }

        this.productImage.setImage(image);
        this.productNameLabel.setText(product.getDescription());
    }

    public void removeClicked(MouseEvent mouseEvent) {
        boolean isInShoppingList = App.user.getShoppingList().remove(this.product);

        if (isInShoppingList) {
            updateLabel();
        } else {
            this.onEmpty.run();
        }
    }

    public void updateLabel() {
        this.inCartLabel.setText(Integer.toString(App.user.getShoppingList().count(product.getEan())));
    }


}
