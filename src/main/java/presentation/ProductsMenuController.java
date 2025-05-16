package presentation;

import businesslogic.ProductBLL;
import dataaccess.ProductDAO;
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
import model.Client;
import model.Product;
import model.Product;

import java.lang.reflect.Field;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controller for Products view. Handles crud operations
 * and displays all products in a table.
 */
public class ProductsMenuController implements Initializable {
    @FXML
    private Button addButton;
    @FXML
    private Button deleteButton;
    @FXML
    private Button editButton;
    @FXML
    private Button backButton;
    @FXML
    private TableView productsTable;

    /**
     * Initializes the table view and generates dynamically table columns
     * @param url
     * @param rb
     */
    public void initialize(URL url, ResourceBundle rb) {
        Arrays.stream(Product.class.getDeclaredFields()).forEach(field -> {
            TableColumn<Product, Object> column = new TableColumn<>(field.getName());
            column.setCellValueFactory(new PropertyValueFactory<>(field.getName()));
            productsTable.getColumns().add(column);
        });

        ProductBLL productBLL = new ProductBLL();
        List<Product> products = productBLL.findAllProducts();
        productsTable.getItems().addAll(products);
    }

    /**
     * Handles the Add button click event. Goes to add product
     */
    @FXML
    public void onAddProductButtonClick() {
        Utility.navigateToView("/add-product-view.fxml", addButton);
    }

    /**
     * Handles the Delete button click event. Deletes the selected product
     */
    @FXML
    public void onDeleteProductButtonClick() {
        Product product = (Product) productsTable.getSelectionModel().getSelectedItem();
        
        if (product != null) {
            try{
                ProductBLL productBLL = new ProductBLL();
                productBLL.deleteProduct(product.getId());
                productsTable.getItems().remove(product);
                Utility.showAlert(Alert.AlertType.INFORMATION, "Product deleted", "Product deleted successfully");
            }
            catch(Exception e){
                Utility.showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
            }
        }
    }

    /**
     * Handles the Edit button click event. Goes to edit product
     */
    @FXML
    public void onEditProductButtonClick() {
        Product Product = (Product) productsTable.getSelectionModel().getSelectedItem();

        if(Product == null) {
            Utility.showAlert(Alert.AlertType.ERROR, "Error", "No Product selected");
            return;
        }

        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/edit-product-view.fxml"));
            Parent root = fxmlLoader.load();

            EditProductController controller = fxmlLoader.getController();
            controller.setProduct(Product);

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
