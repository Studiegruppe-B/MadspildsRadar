package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import main.Offer;
import main.PriceObservation;
import main.WasteRadar;

import java.util.List;

public class OfferScreenController {

    Offer offer;
    Image image;

    @FXML private ListView<PriceObservation> priceHistoryList;
    @FXML private ImageView offerImage;

    @FXML private Label offerDescriptionLabel;
    @FXML private Label offerStockLabel;
    @FXML private Label inCartLabel;
    @FXML private Label offerPriceLabel;
    @FXML private Label originalPriceLabel;

    @FXML
    public void initialize() {

    }

    public void setOffer(Offer offer) {
        this.offer = offer;

        String imageUrl = offer.getProduct().getImageUrl();

        if (imageUrl.equals("null") || imageUrl.equals(App.NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 480, 480, true, true, true);
        }

        offerImage.setImage(image);
        offerPriceLabel.setText(Double.toString(offer.getPrice()));
        offerDescriptionLabel.setText(offer.getProduct().getDescription());
        offerStockLabel.setText(Integer.toString(offer.getStock()));
        originalPriceLabel.setText(Double.toString(offer.getOriginalPrice()));
        // inCartLabel.setText(Integer.toString(App.shoppingList.count(offer.getProduct().getEan())));
    }

    public void onBackButtonClick(){
        SceneManager.switchTo("HomeScreen.fxml");
    }

    public void onRemoveButtonClick(){
        // remove product from shoppingList

    }

    public void onAddButtonClick(){
        // Add product to ShoppingList

    }

    public void showPriceHistory(List<PriceObservation> observations){
        priceHistoryList.getItems().setAll(observations);
    }

}
