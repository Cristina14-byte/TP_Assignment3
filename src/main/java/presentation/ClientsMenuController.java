package presentation;

import businesslogic.ClientBLL;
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

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controller for Clients view. Handles crud operations
 * and displays all clients in a table.
 */
public class ClientsMenuController implements Initializable {

    @FXML
    private Button addButton;
    @FXML
    private Button deleteButton;
    @FXML
    private Button editButton;
    @FXML
    private Button backButton;
    @FXML
    private TableView clientsTable;

    /**
     * Initializes the table view and generates dynamically table columns
     * @param url
     * @param rb
     */
    public void initialize(URL url, ResourceBundle rb) {
        Arrays.stream(Client.class.getDeclaredFields()).forEach(field -> {
            TableColumn<Client, Object> column = new TableColumn<>(field.getName());
            column.setCellValueFactory(new PropertyValueFactory<>(field.getName()));
            clientsTable.getColumns().add(column);
        });

        ClientBLL clientBLL = new ClientBLL();
        List<Client> clients = clientBLL.findAllClients();
        clientsTable.getItems().addAll(clients);
    }

    /**
     * Handles the Add button click event. Goes to add client
     */
    @FXML
    public void onAddClientButtonClick() {
        Utility.navigateToView("/add-client-view.fxml", addButton);
    }

    /**
     * Handles the Delete button click event. Deletes the selected client
     */
    @FXML
    public void onDeleteClientButtonClick() {
        Client client = (Client) clientsTable.getSelectionModel().getSelectedItem();

        if(client != null) {
            try{
                ClientBLL clientBLL = new ClientBLL();
                clientBLL.deleteClient(client.getId());
                clientsTable.getItems().remove(client);
                Utility.showAlert(Alert.AlertType.INFORMATION, "Client deleted", "Client deleted successfully");
            } catch(Exception e){
                Utility.showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
            }
        }
    }

    /**
     * Handles the Edit button click event. Goes to edit client
     */
    @FXML
    public void onEditClientButtonClick() {
        Client client = (Client) clientsTable.getSelectionModel().getSelectedItem();

        if(client == null) {
            Utility.showAlert(Alert.AlertType.ERROR, "Error", "No client selected");
            return;
        }

        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/edit-client-view.fxml"));
            Parent root = fxmlLoader.load();

            EditClientController controller = fxmlLoader.getController();
            controller.setClient(client);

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
