package presentation;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

/**
 * Controller class for the main menu view. Handles navigation
 * to other views.
 */
public class MenuController {
    @FXML
    private Button clientsButton;
    @FXML
    private Button productsButton;
    @FXML
    private Button ordersButton;
    @FXML
    private Button logsButton;

    /**
     * Goes to the clients view
     */
    @FXML
    protected void onClientsButtonClick() {
        Utility.navigateToView("/clients-menu-view.fxml", clientsButton);
    }

    /**
     * Goes to the products view
     */
    @FXML
    protected void onProductsButtonClick() {
        Utility.navigateToView("/products-menu-view.fxml", productsButton);
    }

    /**
     * Goes to the orders view
     */
    @FXML
    protected void onOrdersButtonClick() {
        Utility.navigateToView("/orders-menu-view.fxml", ordersButton);
    }

    /**
     * Goes to the logs view
     */
    @FXML
    protected void onLogsButtonClick() {
        Utility.navigateToView("/logs-menu-view.fxml", logsButton);
    }

}