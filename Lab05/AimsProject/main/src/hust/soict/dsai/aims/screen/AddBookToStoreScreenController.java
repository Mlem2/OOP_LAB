package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.cart.Cart;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.beans.value.*;
import java.util.List;
import java.util.ArrayList;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class AddBookToStoreScreenController {
    private Store store;
    private Cart cart;
    private String title;
    private String category;
    private float cost;
    private List<String> authors = new ArrayList<>();
    private StoreScreen storeScreen;

    @FXML
    private TextArea tfBookAuthors;

    @FXML
    private TextField tfBookCategory;

    @FXML
    private TextField tfBookCost;

    @FXML
    private TextField tfBookTitle;

    @FXML
    void viewStorePressed(ActionEvent event) {
        if (storeScreen != null) {
            storeScreen.setVisible(true);
        } else {
            new StoreScreen(store, cart);
        }
    }

    @FXML
    void viewCartPressed(ActionEvent event) {
        new CartScreen(cart, storeScreen);
    }

    @FXML
    void addDVDPressed(ActionEvent event) {
        new AddDVDScreen(store, storeScreen);
    }

    @FXML
    void addCDPressed(ActionEvent event) {
        new AddCDScreen(store, storeScreen);
    }

    @FXML
    void btnAddPressed(ActionEvent event) {
        try {
            if (title == null || title.isEmpty()) {
                throw new Exception("Please enter a title.");
            }

            if (category == null || category.isEmpty()) {
                throw new Exception("Please enter a category.");
            }

            if (cost <= 0) {
                throw new Exception("Please enter a valid cost.");
            }

            if (authors.isEmpty()) {
                throw new Exception("Please enter at least one author.");
            }
            Book book = new Book(title, category, cost, authors);
            store.addMedia(book);
            store.display();
            storeScreen.updateDisplay();

            tfBookTitle.clear();
            tfBookCategory.clear();
            tfBookCost.clear();
            tfBookAuthors.clear();
            authors.clear();
            
        } catch (Exception e) {
            showErrorDialog("Error", e.getMessage());
        }
    }

    @FXML
    public void initialize() {
        tfBookCategory.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                category = newValue;
            }
        });

        tfBookTitle.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                title = newValue;
            }
        });

        tfBookCost.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                try {
                    cost = Float.parseFloat(newValue);
                } catch (NumberFormatException e) {
                    cost = 0.0f;
                }
            }
        });

        tfBookAuthors.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                String input = tfBookAuthors.getText();
                String[] inputArr = input.split("\\n");

                for (String author : inputArr) {
                    authors.add(author);
                }
            }
        });
    }

    public AddBookToStoreScreenController(Store store, StoreScreen storeScreen) {
        this.store = store;
        this.storeScreen = storeScreen;
        this.cart = StoreScreen.getCart();
    }

    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR); // Gives it a red error icon
        alert.setTitle(title);
        alert.setHeaderText("An error occurred");
        alert.setContentText(message);
        alert.showAndWait();
    }
}