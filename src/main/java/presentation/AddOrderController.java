package presentation;

import businesslogic.BillBLL;
import businesslogic.ClientBLL;
import businesslogic.OrderBLL;
import businesslogic.ProductBLL;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import model.Bill;
import model.Client;
import model.Order;
import model.Product;

import java.net.URL;
import java.time.LocalDateTime;
import java.util.ResourceBundle;

/**
 * Controller to add a new Order to the database
 */
public class AddOrderController implements Initializable {
    @FXML
    private ComboBox clientComboBox;
    @FXML
    private ComboBox productComboBox;
    @FXML
    private TextField quantityTextField;
    @FXML
    private Button addOrderButton;
    @FXML
    private Button backButton;

    /**
     * initializes the combo boxes with the clients' and products' names
     * @param location
     * @param resources
     */
    @FXML
    public void initialize(URL location, ResourceBundle resources) {
        ClientBLL clientBLL = new ClientBLL();
        ProductBLL productBLL = new ProductBLL();

        clientComboBox.getItems().addAll(clientBLL.findAllClients());
        productComboBox.getItems().addAll(productBLL.findAllProducts());
    }

    /**
     * When pressing the addButton, it adds a new order to the database
     */
    @FXML
    public void onAddOrderButtonClick() {
        try {
            Client client = (Client) clientComboBox.getSelectionModel().getSelectedItem();
            Product product = (Product) productComboBox.getSelectionModel().getSelectedItem();
            String quantityString = quantityTextField.getText();

            if (client == null || product == null || quantityString.isEmpty()) {
                Utility.showAlert(Alert.AlertType.WARNING, "WARNING", "Please select everything");
                return;
            }

            int quantity = Integer.parseInt(quantityString);

            if (quantity > product.getStock()) {
                Utility.showAlert(Alert.AlertType.WARNING, "WARNING", "Not enough stock");
                return;
            }

            Order order = new Order(client.getId(), product.getId(), quantity, quantity * product.getPrice());
            OrderBLL orderBLL = new OrderBLL();
            orderBLL.insertOrder(order);

            product.setStock(product.getStock() - quantity);
            ProductBLL productBLL = new ProductBLL();
            productBLL.updateProduct(product);

            BillBLL billBLL = new BillBLL();
            Bill bill = new Bill(product.getId(), order.getQuantity(), order.getQuantity() * product.getPrice(), LocalDateTime.now());
            billBLL.insertBill(bill);

            Utility.showAlert(Alert.AlertType.INFORMATION, "Success", "Order added successfully");

        } catch (NumberFormatException e) {
            Utility.showAlert(Alert.AlertType.WARNING, "WARNING", "Please enter a valid quantity");
        }
        catch(Exception e){
            Utility.showAlert(Alert.AlertType.ERROR, "ERROR", e.getMessage());
        }
    }

    /**
     * goes back to the view orders
     */
    @FXML
    public void onBackButtonClick() {
        Utility.navigateToView("/orders-menu-view.fxml", backButton);
    }
}
