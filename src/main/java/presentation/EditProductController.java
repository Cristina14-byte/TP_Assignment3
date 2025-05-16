package presentation;

import businesslogic.ProductBLL;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import model.Product;

/**
 * Controller to edit a product
 */
public class EditProductController {
    private Product editedProduct;
    @FXML
    private TextField nameTextField;
    @FXML
    private TextField priceTextField;
    @FXML
    private TextField stockTextField;
    @FXML
    private Button editProductButton;
    @FXML
    private Button backButton;

    /**
     * sets the product that will be edited
     * @param product that will be edited
     */
    public void setProduct(Product product) {
        this.editedProduct = product;
        nameTextField.setText(product.getName());
        priceTextField.setText(String.valueOf(product.getPrice()));
        stockTextField.setText(String.valueOf(product.getStock()));
    }

    /**
     * edits the product's data(name, stock and price)
     */
    @FXML
    public void onEditProductButtonClick() {
        try{
            String newName = nameTextField.getText();
            String newPriceString = priceTextField.getText();
            String newStockString = stockTextField.getText();

            if(newName.isEmpty() || newPriceString.isEmpty() || newStockString.isEmpty()) {
                Utility.showAlert(Alert.AlertType.ERROR, "Error", "You need to fill all fields!");
                return;
            }

            double newPrice = Double.parseDouble(newPriceString);
            int newStock = Integer.parseInt(newStockString);

            editedProduct.setName(newName);
            editedProduct.setPrice(newPrice);
            editedProduct.setStock(newStock);

            ProductBLL ProductBLL = new ProductBLL();
            ProductBLL.updateProduct(editedProduct);

            Utility.showAlert(Alert.AlertType.INFORMATION, "Success", "Product updated!");
        } catch(Exception e){
            Utility.showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    /**
     * goes back to the view products
     */
    @FXML
    public void onBackButtonClick() {
        Utility.navigateToView("/products-menu-view.fxml", backButton);
    }
}
