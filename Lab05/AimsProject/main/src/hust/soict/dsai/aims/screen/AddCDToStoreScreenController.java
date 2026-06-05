package hust.soict.dsai.aims.screen;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.collections.*;
import javafx.scene.control.cell.*;
import javafx.beans.value.*;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import java.util.ArrayList;

import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.store.Store;

public class AddCDToStoreScreenController {
    private Store store;
    private Cart cart;
    private StoreScreen storeScreen;

    private String title;
    private String category;
    private float cost;
    private String director;
    private String artist;
    private String trackTitle;
    private int trackLength = 0;

    private ObservableList<Track> trackList = FXCollections.observableArrayList();

    @FXML private Button btnAdd;
    @FXML private Button btnAddTrack;
    @FXML private TableView<Track> tblTrack;
    @FXML private TableColumn<Track, Integer> colTrackLength;
    @FXML private TableColumn<Track, String> colTrackTitle;
    @FXML private TextField tfCDArtist;
    @FXML private TextField tfCDCategory;
    @FXML private TextField tfCDCost;
    @FXML private TextField tfCDDirector;
    @FXML private TextField tfCDTitle;
    @FXML private TextField tfTrackLength;
    @FXML private TextField tfTrackTitle;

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
    void addBookPressed(ActionEvent event) {
        new AddBookScreen(store, storeScreen);
    }

    @FXML
    void btnAddTrackPressed(ActionEvent event) {
        try {
            trackLength = Integer.parseInt(tfTrackLength.getText().trim());
            trackTitle = tfTrackTitle.getText().trim();

            if (!trackTitle.isEmpty()) {
                Track track = new Track(trackTitle, trackLength);
                trackList.add(track);
                tfTrackTitle.clear();
                tfTrackLength.clear();
            }
        } catch (NumberFormatException e) {
            showErrorDialog("Input Error", "Invalid track length entered. Please enter a number.");
        }
    }

    @FXML
    void btnAddPressed(ActionEvent event) throws Exception {
        ArrayList<Track> tracksToSubmit = new ArrayList<>(trackList);

        if (tracksToSubmit.size() == 0) {
            throw new Exception("Please add at least one track.");
        }

        if (title.isEmpty()) {
            throw new Exception("Please enter a title.");
        }

        if (cost <= 0) {
            throw new Exception("Please enter a valid cost.");
        }

        if (artist.isEmpty()) {
            throw new Exception("Please enter an artist.");
        }

        if (category.isEmpty()) {
            throw new Exception("Please enter a category.");
        }

        if (director.isEmpty()) {
            throw new Exception("Please enter a director.");
        }

        CompactDisc cd = new CompactDisc(title, category, director, tracksToSubmit.size(), cost, artist, tracksToSubmit);

        if (store != null) {
            store.addMedia(cd);
        }
        if (storeScreen != null) {
            storeScreen.updateDisplay();
        }

        tfCDTitle.clear();
        tfCDCategory.clear();
        tfCDCost.clear();
        tfCDDirector.clear();
        tfCDArtist.clear();
        trackList.clear();
    }

    @FXML
    public void initialize() {
        colTrackTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colTrackLength.setCellValueFactory(new PropertyValueFactory<>("length"));
        tblTrack.setItems(trackList);

        if (tfCDTitle != null) {
            tfCDTitle.textProperty().addListener((observable, oldValue, newValue) -> title = newValue);
        }
        if (tfCDDirector != null) {
            tfCDDirector.textProperty().addListener((observable, oldValue, newValue) -> director = newValue);
        }
        if (tfCDArtist != null) {
            tfCDArtist.textProperty().addListener((observable, oldValue, newValue) -> artist = newValue);
        }
        if (tfCDCategory != null) {
            tfCDCategory.textProperty().addListener((observable, oldValue, newValue) -> category = newValue);
        }
        if (tfCDCost != null) {
            tfCDCost.textProperty().addListener((observable, oldValue, newValue) -> {
                try {
                    if (!newValue.trim().isEmpty()) {
                        cost = Float.parseFloat(newValue);
                    }
                } catch (NumberFormatException e) {
                    cost = 0.0f;
                }
            });
        }
    }

    public AddCDToStoreScreenController(Store store, StoreScreen storeScreen) {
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