package presentation;

import businesslogic.ClientBLL;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import model.Client;

/**
 * Controller to add a new Client to the database
 */
public class AddClientController {
    @FXML
    private TextField nameTextField;
    @FXML
    private TextField ageTextField;
    @FXML
    private Button addClientButton;
    @FXML
    private Button backButton;

    /**
     * When pressing the addButton, it adds a new client to the database
     */
    @FXML
    public void onAddClientButtonClick() {
        try {
            String clientName = nameTextField.getText();
            String ageString = ageTextField.getText();

            if(clientName.isEmpty() || ageString.isEmpty() ) {
                Utility.showAlert(Alert.AlertType.WARNING, "Error", "Please enter all fields!");
                return;
            }

            int age = Integer.parseInt(ageString);
            Client client = new Client(clientName, age);

            ClientBLL clientBLL = new ClientBLL();
            clientBLL.insertClient(client);
            Utility.showAlert(Alert.AlertType.INFORMATION, "Success", "Client added!");
        } catch(NumberFormatException e) {
            Utility.showAlert(Alert.AlertType.WARNING, "Error", "Please enter a valid age!");
        } catch(Exception e) {
            Utility.showAlert(Alert.AlertType.ERROR, "ERROR", e.getMessage());
        }
    }

    /**
     * goes back to the view clients
     */
    @FXML
    public void onBackButtonClick() {
        Utility.navigateToView("/clients-menu-view.fxml", backButton);
    }
}
