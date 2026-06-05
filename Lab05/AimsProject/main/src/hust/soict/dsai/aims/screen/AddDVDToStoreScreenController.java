package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.cart.Cart;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.beans.value.*;
import javafx.event.ActionEvent;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class AddDVDToStoreScreenController {
    private String title;
    private String category;
    private float cost;
    private String director;
    private int length;

    private Store store;
    private Cart cart;
    private StoreScreen storeScreen;

    @FXML
    private Button addBtn;

    @FXML
    private TextField tfDVDCategory;

    @FXML
    private TextField tfDVDCost;

    @FXML
    private TextField tfDVDDirector;

    @FXML
    private TextField tfDVDLength;

    @FXML
    private TextField tfDVDTitle;

    public AddDVDToStoreScreenController(Store store, StoreScreen storeScreen) {
        this.store = store;
        this.storeScreen = storeScreen;
        this.cart = StoreScreen.getCart();
    }

    @FXML
    void btnAddPressed(ActionEvent event) {
        try {
            if (title == null || title.isEmpty()) {
                throw new Exception("Please enter a title.");
            }
            if (length <= 0) {
                throw new Exception("Please enter a valid length.");
            }
            if (cost <= 0) {
                throw new Exception("Please enter a valid cost.");
            }

            if (tfDVDLength.getText().isEmpty() && tfDVDCategory.getText().isEmpty() && tfDVDDirector.getText().isEmpty() && tfDVDCost.getText().isEmpty()) {
                DigitalVideoDisc dvd = new DigitalVideoDisc(title);
                store.addMedia(dvd);
            } else if (tfDVDDirector.getText().isEmpty() && tfDVDLength.getText().isEmpty()) {
                DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, cost);
                store.addMedia(dvd);
            } else if (tfDVDLength.getText().isEmpty()) {
                DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, cost);
                store.addMedia(dvd);
            } else {
                DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
                store.addMedia(dvd);
            }
            storeScreen.updateDisplay();
            store.display();

            tfDVDTitle.clear();
            tfDVDCategory.clear();
            tfDVDDirector.clear();
            tfDVDLength.clear();
            tfDVDCost.clear();

        } catch (Exception e) {
            showErrorDialog("Error", e.getMessage());
        }
    }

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
    void addCDPressed(ActionEvent event) {
        new AddCDScreen(store, storeScreen);
    }

    @FXML
    void addBookPressed(ActionEvent event) {
        new AddBookScreen(store, storeScreen);
    }

    @FXML
    public void initialize() {
        tfDVDCategory.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                category = newValue;
            }
        });

        tfDVDCost.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                try {
                    cost = Float.parseFloat(newValue);
                } catch (NumberFormatException e) {
                    cost = 0.0f;
                }
            }
        });

        tfDVDLength.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                try {
                    length = Integer.parseInt(newValue);
                } catch (NumberFormatException e) {
                    length = 0;
                }
            }
        });

        tfDVDDirector.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                director = newValue;
            }
        });

        tfDVDTitle.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                title = newValue;
            }
        });
    }

    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR); // Gives it a red error icon
        alert.setTitle(title);
        alert.setHeaderText("An error occurred");
        alert.setContentText(message);
        alert.showAndWait();
    }
}