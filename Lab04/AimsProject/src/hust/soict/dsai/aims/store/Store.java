package hust.soict.dsai.aims.store;

import hust.soict.dsai.aims.media.Media;
import java.util.ArrayList;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>(100);

    public void addMedia(Media media) {
        if (itemsInStore.size() == 100) {
            System.out.println("Store is full");
            return;
        }

        itemsInStore.add(media);
        System.out.println(media.getTitle() + " has been added");
    }

    public void removeMedia(Media media) {
        if (itemsInStore.remove(media)) {
            System.out.println(media.getTitle() + " has been removed");
        } else {
            System.out.println(media.getTitle() + " not in store");
        }
    }

    public void printStore() {
        System.out.println("***********************STORE***********************");
        System.out.println("Store Items:");

        if (itemsInStore.isEmpty()) {
            System.out.println("[The store is currently empty]");
        } else {
            int index = 1;
            for (Media media : itemsInStore) {
                System.out.println(index + ". " + media.toString());
                index++;
            }
        }
        System.out.println("***************************************************");
    }

    public Media searchByTitle(String title) {
        for (Media media : itemsInStore) {
            if (media.getTitle().equalsIgnoreCase(title.trim())) {
                return media;
            }
        }
        return null;
    }
}