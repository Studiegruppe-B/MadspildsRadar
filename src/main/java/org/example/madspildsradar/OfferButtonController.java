package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import main.Offer;


public class OfferButtonController {

    private static String NULL_IMAGE_URL = "https://digitalassets.sallinggroup.com/image/upload/e_trim/c_limit,e_sharpen:80,f_auto,q_auto,w_400,h_400/image";
    private static Image DEFAULT_IMAGE = new Image("https://github.com/Studiegruppe-B/MadspildsRadar/blob/development/data/No_Image.png?raw=true", 80, 80, true, true ,true);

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
            image = DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 80, 80, true, true, true);
        }


        offerView.setImage(image);
        offerPriceLabel.setText(Double.toString(offer.getPrice()));
        offerDescriptionLabel.setText(offer.getProduct().getDescription());
        offerStockLabel.setText(Integer.toString(offer.getStock()));

    }

    public void onOfferViewClick(){

    }

    public void onOfferRemoveClick(){

    }

    public void onOfferAddClick(){

    }
}
