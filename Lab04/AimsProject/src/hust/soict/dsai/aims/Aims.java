package hust.soict.dsai.aims;

import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.cart.Cart;

import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initStoreData();

        int mainChoice;
        do {
            showMenu();
            mainChoice = readChoice(0, 3);
            switch (mainChoice) {
                case 1:
                    handleViewStore();
                    break;
                case 2:
                    handleUpdateStore();
                    break;
                case 3:
                    handleSeeCurrentCart();
                    break;
                case 0:
                    break;
            }
        } while (mainChoice != 0);

        scanner.close();
    }

    private static void initStoreData() {
        Book book = new Book(1, "RandomBook",
                "smth", 19.95f);
        store.addMedia(book);
        DigitalVideoDisc dvd = new DigitalVideoDisc("Star Wars",
                "Science Fiction", "George Lucas", 87, 24.95f);
        store.addMedia(dvd);
        CompactDisc cd = new CompactDisc(1, "RandomCD",
                "smthsmth", "Random director",20, 18.99f, "Random Artist");
        Track track = new Track("Random Track", 12);
        cd.addTrack(track);

        store.addMedia(cd);
    }

    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media’s details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
    }

    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static void handleViewStore() {
        int choice;
        do {
            System.out.println("\n--- Items Currently in Store ---");
            store.printStore();

            storeMenu();
            choice = readChoice(0, 4);
            switch (choice) {
                case 1:
                    handleMediaDetails();
                    break;
                case 2:
                    handleAddMediaToCart();
                    break;
                case 3:
                    handlePlayMediaStore();
                    break;
                case 4:
                    handleSeeCurrentCart();
                    break;
            }
        } while (choice != 0);
    }

    private static void handleMediaDetails() {
        System.out.print("Enter the title of the media: ");
        String title = scanner.nextLine();
        Media media = store.searchByTitle(title);

        if (media == null) {
            System.out.println("Error: Media title not found in store.");
            return;
        }

        System.out.println("\n--- Media Found Details ---");
        System.out.println(media.toString());

        int choice;
        do {
            mediaDetailsMenu();
            choice = readChoice(0, 2);
            switch (choice) {
                case 1:
                    cart.addMedia(media);
                    break;
                case 2:
                    playMediaObject(media);
                    break;
            }
        } while (choice != 0);
    }

    private static void handleAddMediaToCart() {
        System.out.print("Enter the title of the media to add to cart: ");
        String title = scanner.nextLine();
        Media media = store.searchByTitle(title);

        if (media != null) {
            cart.addMedia(media);
        } else {
            System.out.println("Error: Title completely invalid or not found in the store catalog.");
        }
    }

    private static void handlePlayMediaStore() {
        System.out.print("Enter the title of the media to play: ");
        String title = scanner.nextLine();
        Media media = store.searchByTitle(title);

        if (media != null) {
            playMediaObject(media);
        } else {
            System.out.println("Error: Media not found.");
        }
    }

    private static void handleUpdateStore() {
        System.out.println("\n--- Update Store System ---");
        System.out.println("1. Add a media item to store");
        System.out.println("2. Remove a media item from store");
        System.out.println("0. Back");
        int choice = readChoice(0, 2);

        if (choice == 1) {
            System.out.println("Enter type of media (1 for Book, 2 for CD, 3 for DVD): ");
            int type = readChoice(1, 3);
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Title: ");
            String title = scanner.nextLine();
            System.out.print("Enter Category: ");
            String cat = scanner.nextLine();
            System.out.print("Enter Cost: ");
            float cost = Float.parseFloat(scanner.nextLine());

            if (type == 3) {
                System.out.println("DVD stub added!");
            }
        } else if (choice == 2) {
            System.out.print("Enter the title of the media to remove: ");
            String title = scanner.nextLine();
            Media media = store.searchByTitle(title);
            if (media != null) {
                store.removeMedia(media);
                System.out.println("Media successfully dropped from store storage.");
            } else {
                System.out.println("Media matching that name doesn't exist.");
            }
        }
    }

    private static void handleSeeCurrentCart() {
        int choice;
        do {
            System.out.println("\n--- Current Application Cart ---");
            cart.printCart();

            cartMenu();
            choice = readChoice(0, 5);
            switch (choice) {
                case 1:
                    handleFilterCart();
                    break;
                case 2:
                    handleSortCart();
                    break;
                case 3:
                    handleRemoveFromCart();
                    break;
                case 4:
                    handlePlayMediaCart();
                    break;
                case 5:
                    System.out.println("An order has been successfully processed and created!");
                    choice = 0;
                    break;
            }
        } while (choice != 0);
    }

    private static void handleFilterCart() {
        System.out.println("Filter Options: 1. By ID | 2. By Title");
        int option = readChoice(1, 2);
        if (option == 1) {
            System.out.print("Enter ID to filter: ");
            int id = Integer.parseInt(scanner.nextLine());
            cart.filterById(id);
        } else {
            System.out.print("Enter string to filter by title: ");
            String sub = scanner.nextLine();
            cart.filterByTitle(sub);
        }
    }

    private static void handleSortCart() {
        System.out.println("Sort Options: 1. By Title then Cost | 2. By Cost then Title");
        int option = readChoice(1, 2);
        if (option == 1) {
            Collections.sort(cart.getItemsInCart(), Media.COMPARE_BY_TITLE_COST);
            System.out.println("Cart ordered by Title matching parameters.");
        } else {
            Collections.sort(cart.getItemsInCart(), Media.COMPARE_BY_COST_TITLE);
            System.out.println("Cart ordered by Cost matching parameters.");
        }
    }

    private static void handleRemoveFromCart() {
        System.out.print("Enter exact name of item to remove: ");
        String name = scanner.nextLine();
        Media item = cart.searchByTitle(name);
        if (item != null) {
            cart.removeMedia(item);
            System.out.println("Item successfully removed.");
        } else {
            System.out.println("Matching product title inside item cart not found.");
        }
    }

    private static void handlePlayMediaCart() {
        System.out.print("Enter target title of track to play: ");
        String title = scanner.nextLine();
        Media media = cart.searchByTitle(title);
        if (media != null) {
            playMediaObject(media);
        } else {
            System.out.println("This item title could not be found in your active cart.");
        }
    }

    private static void playMediaObject(Media media) {
        if (media instanceof Playable) {
            ((Playable) media).play();
        } else {
            System.out.println("Error: Selected media category type (Book) does not support playback functionality.");
        }
    }

    private static int readChoice(int min, int max) {
        int choice = -1;
        while (choice < min || choice > max) {
            try {
                System.out.print("Selection choice: ");
                choice = Integer.parseInt(scanner.nextLine());
                if (choice < min || choice > max) {
                    System.out.println("Selection outside parameters (" + min + "-" + max + "). Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid numeric standard entered. Try again.");
            }
        }
        return choice;
    }
}