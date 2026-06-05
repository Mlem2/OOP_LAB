package hust.soict.dsai.aims.screen;

import javax.swing.JFrame;
import hust.soict.dsai.aims.cart.Cart;

import javafx.embed.swing.JFXPanel;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import java.io.IOException;
import javafx.application.Platform;

public class CartScreen extends JFrame {
    private Cart cart;

    private StoreScreen storeScreen;
    public CartScreen(Cart cart, StoreScreen storeScreen) {
        super();

        this.cart = cart;
        this.storeScreen = storeScreen;

        JFXPanel fxPanel = new JFXPanel();
        this.add(fxPanel);

        this.setTitle("Cart");
        this.setSize(1024, 768);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/hust/soict/dsai/aims/screen/Cart.fxml"));
                    CartScreenController controller = new CartScreenController(cart, storeScreen);
                    loader.setController(controller);
                    Parent root = loader.load();
                    fxPanel.setScene(new Scene(root));
                    java.awt.EventQueue.invokeLater(() -> {
                        setVisible(true);
                    });
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}