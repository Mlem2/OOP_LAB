package hust.soict.dsai.aims.cart;

import hust.soict.dsai.aims.media.Media;
import java.util.ArrayList;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private ArrayList<Media> itemsOrdered = new ArrayList<Media>();

    public ArrayList<Media> getItemsInCart() {
        return this.itemsOrdered;
    }

    public void addMedia(Media media) {
        if (itemsOrdered.size() == MAX_NUMBERS_ORDERED) {
            System.out.println("Cart is full");
            return;
        }
        itemsOrdered.add(media);
        System.out.println(media.getTitle() + " has been added");
    }

    public void removeMedia(Media media) {
        if (itemsOrdered.remove(media)) {
            System.out.println(media.getTitle() + " has been removed.");
        } else {
            System.out.println(media.getTitle() + " does not exist.");
        }
    }

    public float totalCost() {
        float total = 0;
        for (Media item : itemsOrdered) {
            total += item.getCost();
        }
        return total;
    }

    public void clearCart() {
        itemsOrdered.clear();
        System.out.println("The cart has been emptied.");
    }

    public void printCart() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        if (itemsOrdered.isEmpty()) {
            System.out.println("[Your cart is empty]");
        } else {
            for (Media item : itemsOrdered) {
                System.out.println(item.toString());
            }
        }
        System.out.println("Total cost: " + totalCost() + " $");
        System.out.println("**************************************************");
    }

    public Media searchByTitle(String title) {
        for (Media item : itemsOrdered) {
            if (item.getTitle().equalsIgnoreCase(title.trim())) {
                return item;
            }
        }
        return null;
    }

    public void filterById(int id) {
        System.out.println("--- Filtering Cart by ID: " + id + " ---");
        boolean found = false;
        for (Media item : itemsOrdered) {
            if (item.getId() == id) {
                System.out.println(item.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching media item with ID " + id + " found in your cart.");
        }
    }

    public void filterByTitle(String title) {
        System.out.println("--- Filtering Cart by Title: \"" + title + "\" ---");
        boolean found = false;
        for (Media item : itemsOrdered) {
            if (item.getTitle().toLowerCase().contains(title.toLowerCase().trim())) {
                System.out.println(item.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching media containing \"" + title + "\" found in your cart.");
        }
    }

    public void searchById(int id) {
        filterById(id);
    }
}