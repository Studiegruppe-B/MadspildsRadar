package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import main.ShoppingListEntry;

public class ShoppingListRowController implements Updatable {

    private Runnable onEmpty = () -> {}; // Runs when the entry doesn't exist in the ShoppingList anymore.

    ShoppingListEntry entry;

    @FXML ImageView productImage;
    @FXML Label inCartLabel;
    @FXML Label productNameLabel;

    @Override
    public void update() {
        updateLabel();
    }

    public void setOnEmpty(Runnable onEmpty) {
        this.onEmpty = onEmpty;
    }

    public void setEntry(ShoppingListEntry entry) {
        this.entry = entry;
        String imageUrl = entry.getProduct().getImageUrl();
        Image image;

        if (imageUrl.equals("null") || imageUrl.equals(App.NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 50, 50, true, true, true);
        }

        this.inCartLabel.setText(Integer.toString(App.user.getShoppingList().count(entry.getProduct().getEan())));
        this.productImage.setImage(image);
        this.productNameLabel.setText(entry.getProduct().getDescription());
    }

    public void removeClicked(MouseEvent mouseEvent) {
        boolean isInShoppingList = App.user.getShoppingList().remove(this.entry);

        if (isInShoppingList) {
            updateLabel();
        } else {
            this.onEmpty.run();
        }
    }

    public void addClicked(MouseEvent mouseEvent) {
        App.user.getShoppingList().add(this.entry);
        updateLabel();
    }

    public void updateLabel() {
        this.inCartLabel.setText(Integer.toString(App.user.getShoppingList().count(entry.getProduct().getEan())));
    }
}
