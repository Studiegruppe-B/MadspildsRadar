package org.example.madspildsradar;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import main.Offer;
import main.Store;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StoreOffersController {

    @FXML private FlowPane offerFlowPane;
    @FXML private Label storeName;

    private Store store;

    private final Map<String, List<Node>> cardsByStore = new HashMap<>();

    public void setStore(Store store) {
        this.store = store;
        List<Node> cards = cardsByStore.computeIfAbsent(store.getId(), id -> createCards(store));

        offerFlowPane.getChildren().setAll(cards);
        storeName.setText(store.getName());
    }

    public List<Node> createCards(Store store) {
        List<Node> cards = new ArrayList<>();
        for (Offer o : store.getOffers()) {
            Parent card = createCard(o);
            if (card !=null) {
                cards.add(card);
            }
        }
        return cards;
    }

    public Parent createCard(Offer o) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("OfferButton.fxml"));

        try {
            Parent offerCard = loader.load();
            OfferButtonController controller = loader.getController();
            offerCard.setCache(true);
            offerCard.setCacheHint(javafx.scene.CacheHint.SPEED);
            controller.setOffer(o);
            return offerCard;
        } catch (IOException e) {
            System.out.println(e);
        }

        return null;
    }

    @FXML
    private void onBackButtonClick(){
        SceneManager.switchTo("StoresScreen.fxml");
    }


    @FXML
    private void onExitButtonClick() {
        Platform.exit();
    }
}
