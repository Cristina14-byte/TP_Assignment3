package presentation;

import businesslogic.ClientBLL;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import model.Client;


/**
 * Controller to edit a client
 */
public class EditClientController {
    private Client editedClient;
    @FXML
    private TextField nameTextField;
    @FXML
    private TextField ageTextField;
    @FXML
    private Button editClientButton;
    @FXML
    private Button backButton;

    /**
     * sets the client that will be edited
     * @param client that will be edited
     */
    public void setClient(Client client) {
        this.editedClient = client;
        nameTextField.setText(client.getName());
        ageTextField.setText(String.valueOf(client.getAge()));
    }

    /**
     * edits the client's data(name and age)
     */
    @FXML
    public void onEditClientButtonClick() {
        try{
            String newName = nameTextField.getText();
            String newAgeString = ageTextField.getText();

            if(newName.isEmpty() || newAgeString.isEmpty()) {
                Utility.showAlert(Alert.AlertType.ERROR, "Error", "You need to fill all fields!");
                return;
            }

            int newAge = Integer.parseInt(newAgeString);

            editedClient.setName(newName);
            editedClient.setAge(newAge);

            ClientBLL clientBLL = new ClientBLL();
            clientBLL.updateClient(editedClient);

            Utility.showAlert(Alert.AlertType.INFORMATION, "Success", "Client updated!");

        } catch(Exception e){
            Utility.showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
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
