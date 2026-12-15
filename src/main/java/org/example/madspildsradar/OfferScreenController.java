package org.example.madspildsradar;

import javafx.fxml.FXML;
import com.gluonhq.charm.glisten.control.Icon;
import javafx.scene.control.Tooltip;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import main.Offer;
import main.PriceObservation;
import main.Product;
import main.WasteRadar;

import java.util.List;

public class OfferScreenController {

    @FXML private Icon addButton;
    @FXML private Tooltip cartTooltip;
    @FXML private Icon removeButton;
    @FXML private Tooltip removeTooltip;
    Offer offer;

    Image image;

    @FXML private ListView<PriceObservation> priceHistoryList;
    @FXML private ImageView offerImage;

    @FXML private Label offerDescriptionLabel;
    @FXML private Label offerStockLabel;
    @FXML private Label inCartLabel;
    @FXML private Label offerPriceLabel;
    @FXML private Label originalPriceLabel;
    @FXML private Label offerEndTime;

    public void setOffer(Offer offer) {
        this.offer = offer;

        String offerPrice = Double.toString(offer.getPrice());
        String productDescription = offer.getProduct().getDescription();
        String offerStock = Integer.toString(offer.getStock());
        String originalPrice = Double.toString(offer.getOriginalPrice());
        String inCart = Integer.toString(App.shoppingList.count(offer.getProduct().getEan()));
        String imageUrl = offer.getProduct().getImageUrl();
        String endTime = offer.getEndTime();

        if (imageUrl.equals("null") || imageUrl.equals(App.NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 480, 480, true, true, true);
        }

        offerImage.setImage(image);
        offerPriceLabel.setText(offerPrice);
        offerDescriptionLabel.setText(productDescription);
        offerStockLabel.setText(offerStock);
        originalPriceLabel.setText(originalPrice);
        inCartLabel.setText(inCart);
        offerEndTime.setText(endTime);

        showPriceHistory(offer.getProduct().getPriceHistory().getObservations());
    }

    private void updateCart() {
        inCartLabel.setText(Integer.toString(App.shoppingList.count(offer.getProduct().getEan())));
    }

    public void onBackButtonClick(){
        SceneManager.switchTo("StoreOffers.fxml");
    }

    public void onRemoveButtonClick(MouseEvent event) {
        Product product = offer.getProduct();
        System.out.println("Removed " + product.getDescription() + " from the shopping list.");
        App.user.unsaveProduct(product);
        updateCart();

        int quantity = App.user.getShoppingList().count(product.getEan());
        removeTooltip.setText("Removed from cart x" + quantity);
        removeTooltip.show(removeButton,
                event.getScreenX() + 10, event.getScreenY() + 10);
    }

    public void onAddButtonClick(MouseEvent event) {
        Product product = offer.getProduct();
        System.out.println("Added " + product.getDescription() + " to the shopping list.");
        App.user.saveProduct(product);
        updateCart();

        int quantity = App.user.getShoppingList().count(product.getEan());
        cartTooltip.setText("Added to cart x" + quantity);
        cartTooltip.show(addButton,
                event.getScreenX() + 10, event.getScreenY() + 10);
    }

    public void showPriceHistory(List<PriceObservation> observations){
        priceHistoryList.getItems().setAll(observations);
    }



    public void onCartExit() {
        cartTooltip.hide();
        cartTooltip.setText("Add to cart");
    }

    public void onRemoveExit() {
        removeTooltip.hide();
        removeTooltip.setText("Remove from cart");
    }
}
