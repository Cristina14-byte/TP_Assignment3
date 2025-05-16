package presentation;

import businesslogic.BillBLL;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import model.Bill;

import java.net.URL;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controller for Logs view. Displays all issued bills in a table
 */
public class LogsMenuController implements Initializable {
    @FXML
    private TableView logsTable;
    @FXML
    private Button backButton;

    /**
     * Initializes the table view and generates table columns
     * @param url
     * @param rb
     */
    public void initialize(URL url, ResourceBundle rb) {
        TableColumn<Bill, Integer> orderIdColumn = new TableColumn<>("Order ID");
        orderIdColumn.setCellValueFactory(cellData ->
                new ReadOnlyObjectWrapper<>(cellData.getValue().orderId())
        );

        TableColumn<Bill, Integer> quantityColumn = new TableColumn<>("Quantity");
        quantityColumn.setCellValueFactory(cellData ->
                new ReadOnlyObjectWrapper<>(cellData.getValue().quantity())
        );

        TableColumn<Bill, Double> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(cellData ->
                new ReadOnlyObjectWrapper<>(cellData.getValue().price())
        );

        TableColumn<Bill, LocalDateTime> issuedAtColumn = new TableColumn<>("Issued At");
        issuedAtColumn.setCellValueFactory(cellData ->
                new ReadOnlyObjectWrapper<>(cellData.getValue().issuedAt())
        );

        logsTable.getColumns().addAll(orderIdColumn, quantityColumn, priceColumn, issuedAtColumn);

        BillBLL billBLL = new BillBLL();
        List<Bill> bills = billBLL.findAllBills();
        logsTable.getItems().addAll(bills);
    }

    /**
     * Goes back to the main menu
     */
    @FXML
    public void onBackButtonClick() {
        Utility.navigateToView("/menu-view.fxml", backButton);
    }
}
