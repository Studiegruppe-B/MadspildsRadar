package org.example.madspildsradar;

import com.gluonhq.charm.glisten.visual.MaterialDesignIcon;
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


    private int clickCount = 0;

    @FXML private Icon offerAdd;
    @FXML private Icon watchlistAdd;
    @FXML private Tooltip cartTooltip;
    @FXML Tooltip watichlistTooltip;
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
        watchlistAdd.setContent(App.wasteRadar.getUser().getWatchList().contains(offer.getProduct().getEan()) ? MaterialDesignIcon.BOOKMARK : MaterialDesignIcon.BOOKMARK_BORDER) ;
    }

    public void onOfferViewClick(){
        SceneManager.<OfferScreenController>switchTo("OfferScreen.fxml", controller -> {
            controller.setOffer(this.offer);
        });
    }

    public void onOfferAddClick(MouseEvent event) {
        Product product = offer.getProduct();
        App.user.getShoppingList().add(new ShoppingListEntry(product));
        System.out.println("Added " + product.getDescription() + " to the shopping list.");

        clickCount++;
        cartTooltip.setText("Added to cart x" + clickCount);
        cartTooltip.show(offerAdd, event.getScreenX() + 10, event.getScreenY() + 10);
    }

    public void onWatchListAddClick(MouseEvent event) {
        Product product = offer.getProduct();
        if (App.wasteRadar.getUser().getWatchList().contains(product.getEan())) {
            App.wasteRadar.getUser().getWatchList().remove(product);
            System.out.println("Removed " + product.getDescription() + " from the watch list.");

            watichlistTooltip.setText("Removed from watchlist");
            watichlistTooltip.show(watchlistAdd, event.getScreenX() + 10, event.getScreenY() + 10);
            watchlistAdd.setContent(MaterialDesignIcon.BOOKMARK_BORDER);
        } else {
            App.wasteRadar.getUser().getWatchList().add(product);
            System.out.println("Added " + product.getDescription() + " to the watch list.");

            watichlistTooltip.setText("Added to watchlist");
            watichlistTooltip.show(watchlistAdd, event.getScreenX() + 10, event.getScreenY() + 10);
            watchlistAdd.setContent(MaterialDesignIcon.BOOKMARK);
        }
    }

    public void onCartExit() {
        clickCount = 0;
        cartTooltip.hide();
        cartTooltip.setText("Add to cart");
    }
    public void onWatchListExit() {
        watichlistTooltip.hide();
        watichlistTooltip.setText("Add to watchlist");
    }


}
