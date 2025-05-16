package presentation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 * Utility class for common operations in JavaFX
 */
public class Utility {
    /**
     * Goes to a new view specified in the fxmlFile
     * @param fxmlFile of the new Scene
     * @param button that needs to be pressed in order to go to the new scene
     */
    public static void navigateToView(String fxmlFile, Button button){
        try{
            Stage stage = (Stage) button.getScene().getWindow();
            Parent root = FXMLLoader.load(Utility.class.getResource(fxmlFile));
            stage.getScene().setRoot(root);

        } catch(Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Eroare", "");
        }
    }

    /**
     * Pops up an alert
     * @param alertType INFORMATION, WARNING, ERROR
     * @param title of the alert
     * @param content message of the alert
     */
    public static void showAlert(Alert.AlertType alertType, String title, String content){
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
