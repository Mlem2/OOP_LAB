package hust.soict.dsai.aims.screen;

import javax.swing.JFrame;
import hust.soict.dsai.aims.store.Store;
import javafx.embed.swing.JFXPanel;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import java.io.IOException;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class AddDVDScreen extends JFrame {
    private Store store;
    private StoreScreen storeScreen;

    public AddDVDScreen(Store store, StoreScreen storeScreen) {
        this.store = store;
        this.storeScreen = storeScreen;

        this.setTitle("Add DVD");
        this.setSize(650, 450);
        this.setLocationRelativeTo(null);

        JFXPanel fxPanel = new JFXPanel();
        this.add(fxPanel);

        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("AddDVDToStore.fxml"));

                    AddDVDToStoreScreenController controller = new AddDVDToStoreScreenController(store, storeScreen);
                    loader.setController(controller);

                    Parent root = loader.load();
                    fxPanel.setScene(new Scene(root));

                    java.awt.EventQueue.invokeLater(() -> {
                        setVisible(true);
                    });

                } catch (IOException e) {
                    showErrorDialog("Loading Error", "Failed to load FXML file correctly.");
                    e.printStackTrace();
                }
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