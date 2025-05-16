package presentation;

import businesslogic.ProductBLL;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import model.Product;

/**
 * Controller to add a new Product to the database
 */
public class AddProductController {
    @FXML
    private TextField nameTextField;
    @FXML
    private TextField priceTextField;
    @FXML
    private TextField stockTextField;
    @FXML
    private Button addProductButton;
    @FXML
    private Button backButton;

    /**
     * When pressing the addButton, it adds a new product to the database
     */
    @FXML
    public void onAddProductButtonClick() {
        try {
            String name = nameTextField.getText();
            String priceString = priceTextField.getText();
            String stockString = stockTextField.getText();

            if (name.isEmpty() || priceString.isEmpty() || stockString.isEmpty()) {
                Utility.showAlert(Alert.AlertType.WARNING, "Error", "Please fill all the fields!");
                return;
            }

            double price = Double.parseDouble(priceString);
            int stock = Integer.parseInt(stockString);

            Product product = new Product(name, price, stock);

            ProductBLL productBLL = new ProductBLL();
            productBLL.insertProduct(product);
            Utility.showAlert(Alert.AlertType.INFORMATION, "Success", "Product added!");
        } catch (NumberFormatException e) {
                Utility.showAlert(Alert.AlertType.WARNING, "Error", "Please enter a valid stock and price!");
        } catch (Exception e) {
            Utility.showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    /**
     * goes back to the view orders
     */
    public void onBackButtonClick() {
        Utility.navigateToView("/products-menu-view.fxml", backButton);
    }
}
