package presentation;

import businesslogic.ClientBLL;
import businesslogic.OrderBLL;
import businesslogic.ProductBLL;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import model.Order;
import model.Product;

/**
 * Controller to edit an order
 */
public class EditOrderController {

    private Order editedOrder;
    private Product product;

    @FXML
    private TextField quantityTextField;
    @FXML
    private Button editOrderButton;
    @FXML
    private Button backButton;

    /**
     * sets the order that will be edited
     * @param order that will be edited
     */
    public void setOrder(Order order) {
        this.editedOrder = order;

        ClientBLL clientBLL = new ClientBLL();
        ProductBLL productBLL = new ProductBLL();

        quantityTextField.setText(String.valueOf(order.getQuantity()));
    }

    /**
     *  sets the product of the order that will be edited
     * @param product the product that is in the order
     */
    public void setProduct(Product product) {
        this.product = product;
    }

    /**
     * edits the order's data(quantity of the product)
     */
    @FXML
    public void onEditOrderButtonClick() {
        try{
            String quantityString = quantityTextField.getText();

            if(quantityString.isEmpty()) {
                Utility.showAlert(Alert.AlertType.ERROR, "Error", "Please select everything");
                return;
            }

            int quantity = Integer.parseInt(quantityString);

            int productFinalStock = editedOrder.getQuantity() + product.getStock() - quantity;
            product.setStock(productFinalStock);
            ProductBLL productBLL = new ProductBLL();
            productBLL.updateProduct(product);

            editedOrder.setQuantity(quantity);
            editedOrder.setPrice(product.getPrice() * quantity);

            OrderBLL orderBLL = new OrderBLL();
            orderBLL.updateOrder(editedOrder);

            Utility.showAlert(Alert.AlertType.INFORMATION, "Success", "Order updated");
        } catch(Exception e){
            Utility.showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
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
