package hust.soict.dsai.aims.cart;

import java.util.Collections;

import hust.soict.dsai.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Cart {

    private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();

    public void addMedia(Media media) throws Exception {
        if (media == null) {
            throw new Exception("Media cannot be null!");
        } else {
            itemsOrdered.add(media);

        }
    }

    public void removeMedia(Media media) throws Exception{
        if (media == null) {
            throw new Exception("Media cannot be null!");
        }
    }

    public float totalCost() {
        float total = 0.0f;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }

    public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

    public int size() {
        return itemsOrdered.size();
    }

    public void clearCart() {
        itemsOrdered.clear();
    }
}