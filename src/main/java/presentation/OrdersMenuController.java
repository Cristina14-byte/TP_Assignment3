package presentation;

import businesslogic.OrderBLL;
import businesslogic.ProductBLL;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Order;
import model.Product;

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controller for Orders view. Handles crud operations
 * and displays all orders in a table.
 */
public class OrdersMenuController implements Initializable {
    @FXML
    private Button addButton;
    @FXML
    private Button deleteButton;
    @FXML
    private Button editButton;
    @FXML
    private Button backButton;
    @FXML
    private TableView ordersTable;

    /**
     * Initializes the table view and generates dynamically table columns
     * @param url
     * @param rb
     */
    public void initialize(URL url, ResourceBundle rb) {
        Arrays.stream(Order.class.getDeclaredFields()).forEach(field -> {
            TableColumn<Order, Object> column = new TableColumn<>(field.getName());
            column.setCellValueFactory(new PropertyValueFactory<>(field.getName()));
            ordersTable.getColumns().add(column);
        });

        OrderBLL orderBLL = new OrderBLL();
        List<Order> orders = orderBLL.findAllOrders();
        ordersTable.getItems().addAll(orders);
    }

    /**
     * Handles the Add button click event. Goes to add order
     */
    @FXML
    public void onAddOrderButtonClick() {
        Utility.navigateToView("/add-order-view.fxml", addButton);
    }

    /**
     * Handles the Delete button click event. Deletes the selected order
     */
    @FXML
    public void onDeleteOrderButtonClick() {
        Order order = (Order) ordersTable.getSelectionModel().getSelectedItem();

        if (order != null) {
            try{
                OrderBLL orderBLL = new OrderBLL();
                orderBLL.deleteOrder(order.getId());
                ordersTable.getItems().remove(order);
                Utility.showAlert(Alert.AlertType.INFORMATION, "Order deleted", "Order deleted successfully");
            }
            catch(Exception e){
                Utility.showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
            }
        }
    }

    /**
     * Handles the Edit button click event. Goes to edit order
     */
    @FXML
    public void onEditOrderButtonClick() {
        Order order = (Order) ordersTable.getSelectionModel().getSelectedItem();

        if(order == null){
            Utility.showAlert(Alert.AlertType.INFORMATION, "Error", "No order selected");
            return;
        }

        try{

            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/edit-order-view.fxml"));
            Parent root = fxmlLoader.load();

            EditOrderController controller = fxmlLoader.getController();
            controller.setOrder(order);

            ProductBLL productBLL = new ProductBLL();
            int productId = order.getProductId();
            Product product = productBLL.findProductById(productId);
            controller.setProduct(product);

            Stage stage = (Stage) editButton.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch(Exception e){
            Utility.showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    /**
     * Goes back to the main menu
     */
    @FXML
    public void onBackButtonClick() {
        Utility.navigateToView("/menu-view.fxml", backButton);
    }
}
