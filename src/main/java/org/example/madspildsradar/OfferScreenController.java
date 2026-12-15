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

    private int clickCount = 0;

    Offer offer;
    Image image;

    @FXML private Icon addButton;
    @FXML private Tooltip cartTooltip;
    @FXML private Icon removeButton;
    @FXML private Tooltip removeTooltip;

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
        String inCart = Integer.toString(App.user.getShoppingList().count(offer.getProduct().getEan()));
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
        inCartLabel.setText(Integer.toString(App.user.getShoppingList().count(offer.getProduct().getEan())));
    }

    public void onBackButtonClick(){
        SceneManager.switchTo("StoreOffers.fxml");
    }

    public void onRemoveButtonClick(MouseEvent event) {
        Product product = offer.getProduct();
        App.user.unsaveProduct(product);
        updateCart();

        clickCount++;
        removeTooltip.setText("Removed from cart x" + clickCount);
        removeTooltip.show(removeButton, event.getScreenX() + 10, event.getScreenY() + 10);
    }

    public void onAddButtonClick(MouseEvent event) {
        Product product = offer.getProduct();
        App.user.saveProduct(product);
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
