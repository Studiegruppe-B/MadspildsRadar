package org.example.madspildsradar;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import main.Product;

public class ProductButtonController {

    private static String NULL_IMAGE_URL = "https://digitalassets.sallinggroup.com/image/upload/e_trim/c_limit,e_sharpen:80,f_auto,q_auto,w_400,h_400/image";

    Product product;

    @FXML
    public void onProductViewClick(){

    }

    @FXML ImageView productView;
    @FXML Label productDescription;


    public void setProduct(Product product) {
        this.product = product;

        String imageUrl = product.getImageUrl();
        Image image;
        if (imageUrl.equals("null") || imageUrl.equals(NULL_IMAGE_URL)){
            image = App.DEFAULT_IMAGE;
        } else {
            image = new Image(imageUrl, 80, 80, true, true, true);
        }


        productView.setImage(image);
        productDescription.setText(product.getDescription());

    }
}
