package org.example.madspildsradar;

import javafx.fxml.FXML;
import com.gluonhq.charm.glisten.control.Icon;
import javafx.scene.control.Tooltip;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import main.Offer;
import main.Product;
import main.ShoppingListEntry;

public class OfferButtonController {
    @FXML private Icon offerAdd;
    @FXML private Tooltip cartTooltip;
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

    public void onOfferAddClick(MouseEvent event) {
        Product product = offer.getProduct();
        System.out.println("Added " + product.getDescription() + " to the shopping list.");
        App.user.saveProduct(product);

        int quantity = App.user.getShoppingList().count(product.getEan());
        cartTooltip.setText("Added to cart x" + quantity);
        cartTooltip.show(offerAdd,
                event.getScreenX() + 10, event.getScreenY() + 10);
    }


    public void onCartExit() {
        cartTooltip.hide();
        cartTooltip.setText("Add to cart");
    }
}
