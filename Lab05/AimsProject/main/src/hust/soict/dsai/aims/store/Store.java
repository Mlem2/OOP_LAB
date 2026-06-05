package hust.soict.dsai.aims.store;

import java.util.ArrayList;

import hust.soict.dsai.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<>();

    public void addMedia(Media media) {
        if (media != null) {
            itemsInStore.add(media);
        } else {
            System.out.println("ERROR: Cannot add null media to store.");
        }
    }

    public void display(){
        for (Media media: itemsInStore){
            System.out.println(media);
        }
    }

    public void removeMedia(Media media) {
        if (media != null) {
            itemsInStore.remove(media);
        } else {
            System.out.println("ERROR: Cannot remove null media from store.");
        }
    }

    public ArrayList<Media> getItemsInStore() {
        return itemsInStore;
    }
}