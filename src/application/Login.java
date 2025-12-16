package application;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.text.Text;

public class Login {
    @FXML
    private TextField textField;

    private static String username;

    public void clickStart(ActionEvent event) {
        if (textField != null) {
            String input = textField.getText();
            Login.setUsername(input);

            try {
                // Load the MainMenu.fxml file
                FXMLLoader loader = new FXMLLoader(getClass().getResource("MainMenu.fxml"));
                Parent root = loader.load();
                Scene scene = new Scene(root);

                // Get the stage from the event source
                Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();

                // Set the new scene on the stage
                stage.setScene(scene);
                stage.show();

                // Find the Text element in MainMenu.fxml and set its text
                Text usernameText = (Text) scene.lookup("#usernameText");
                usernameText.setText(Login.getUsername()); // Set the username

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void setUsername(String input) {
        username = input;
    }

    public static String getUsername() {
        return username;
    }
}