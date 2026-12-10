package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import main.Offer;
import main.Product;


public class OfferButtonController {

    private static String NULL_IMAGE_URL = "https://digitalassets.sallinggroup.com/image/upload/e_trim/c_limit,e_sharpen:80,f_auto,q_auto,w_400,h_400/image";

    Product product;

    Offer offer;

    @FXML ImageView offerView;
    @FXML Label offerCardLabel;
    @FXML Label offerStockLabel;
    @FXML Label offerDescriptionLabel;
    @FXML Label offerPriceLabel;

    public void setOffer(Offer offer) {
        this.offer = offer;

        String imageUrl = offer.getProduct().getImageUrl();
        Image image;
        if (imageUrl.equals("null") || imageUrl.equals(NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 80, 80, true, true, true);
        }


        offerView.setImage(image);
        offerPriceLabel.setText(Double.toString(offer.getPrice()));
        offerDescriptionLabel.setText(offer.getProduct().getDescription());
        offerStockLabel.setText(Integer.toString(offer.getStock()));

    }


    public void onOfferViewClick(){
        SceneManager.switchTo("ProductScreen.fxml");
    }

    public void onOfferRemoveClick(){

    }

    public void onOfferAddClick(){

    }
}
