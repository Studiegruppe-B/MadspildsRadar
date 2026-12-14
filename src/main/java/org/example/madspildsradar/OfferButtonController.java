package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import main.Offer;
import main.Product;
import main.ShoppingListEntry;

public class OfferButtonController {
    Offer offer;
    Image image;

    @FXML ImageView offerView;
    @FXML Label offerStockLabel;
    @FXML Label offerDescriptionLabel;
    @FXML Label offerPriceLabel;
    @FXML Text offerOriginalPriceText;

    public void setOffer(Offer offer) {
        this.offer = offer;

        String imageUrl = offer.getProduct().getImageUrl();
        if (imageUrl.equals("null") || imageUrl.equals(App.NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = App.imageCache.computeIfAbsent(imageUrl, (s) ->new Image(s, 95, 95, true, true, true));
        }

        offerView.setImage(image);
        offerPriceLabel.setText(Double.toString(offer.getPrice()));
        offerDescriptionLabel.setText(offer.getProduct().getDescription());
        offerStockLabel.setText(Integer.toString(offer.getStock()));
        offerOriginalPriceText.setText(Double.toString(offer.getOriginalPrice()));
    }

    public void onOfferViewClick(){
        SceneManager.<OfferScreenController>switchTo("OfferScreen.fxml", controller -> {
            controller.setOffer(this.offer);
        });
    }

    public void onOfferAddClick(){
        Product product = offer.getProduct();
        System.out.println("Added " + product.getDescription() + " to the shopping list.");
        App.user.getShoppingList().add(new ShoppingListEntry(offer.getProduct()));
    }
}
