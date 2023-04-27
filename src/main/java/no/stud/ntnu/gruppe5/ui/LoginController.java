package no.stud.ntnu.gruppe5.ui;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import javafx.util.Duration;
import no.stud.ntnu.gruppe5.logic.Database;

/**
 * Controller for the login page of the application.
 * Check if the login is correct and corresponds with the
 * accountsandpasswords database in resources
 */
public class LoginController implements Initializable {

    private String accountsAndPasswords = "Data/DataFiles/accountsAndPasswords.txt";
    @FXML
    private ImageView econTitle;
    @FXML
    private Button loginButton;
    @FXML
    private Label wrongLogin;
    @FXML
    private Label wrongUser;
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;
    @FXML
    private TextField name;

    /**
     * This method is inherited from Initializable. When this class is used, this code is initialized.
     * @param url The location of the FXML file that contains the controller
     * @param resourceBundle The resource bundle of the FXML file
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(econTitle);
        translate.setDuration(Duration.millis(3000));
        translate.setCycleCount(TranslateTransition.INDEFINITE);
        translate.setByY(-15);
        translate.setAutoReverse(true);
        translate.play();
        FadeTransition fade = new FadeTransition();
        fade.setNode(econTitle);
        fade.setDuration(Duration.millis(2000));
        fade.setInterpolator(Interpolator.LINEAR);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();
        loginButton.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                loginButton.fire();
            }
        });
        password.setOnKeyPressed(textEvent -> {
            if (textEvent.getCode() == KeyCode.ENTER) {
                loginButton.fire();
            }
        });
    }

    /**
     * This method closes brings the user back to the login screen.
     *
     * @throws IOException Exception
     */
    public void back() throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.changeScene("fxmlLogin.fxml");
    }

    /**
     * Checks if the user given exists in the database.
     *
     * @throws IOException Exception
     */
    @FXML
    private void checkLogin() throws IOException {
        EconMeApplication m = new EconMeApplication();

        try (BufferedReader reader = new BufferedReader(new FileReader(accountsAndPasswords))) {
            String line = reader.readLine();
            boolean userExist = false;

            while (line != null) {
                String[] fields = line.split(",");
                try(FileWriter writer = new FileWriter("Data/DataFiles/activeAccount.txt")) {
                    for(String info : fields){
                        writer.write(info);
                        writer.write("\n");
                        writer.flush();
                    }
                }
                if (fields[1].equals(username.getText().trim())) {
                    userExist = true;
                    if (fields[2].equals(password.getText())) {
                        m.selectEdition(new Stage());
                        break;

                    } else {
                        //Wrong password
                        wrongLogin.setText("Wrong password!");
                    }
                }
                // Reads next line of text from an input source
                line = reader.readLine();
            }
            if (!userExist) {
                // Informs the user that it is not an account
                wrongLogin.setText("User does not exist");
            }
        } catch (
                IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Creates a new user by changing the scene to "createNewUser.fxml".
     *
     * @param event Clickable button
     * @throws IOException Exception
     */
    public void createNewUser(ActionEvent event) throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.changeScene("createNewUser.fxml");
    }

    /**
     * Sets a new user and checks if the entered username already exist in the database.
     * Gives the user feedback if the user already exists. Creates and stores new user
     * in database "accountsAndPasswords.txt" if successful
     *
     * @param actionEvent User clicks on "create user" button
     */
    public void setNewUser(ActionEvent actionEvent) {
        EconMeApplication m = new EconMeApplication();
        if (!username.getText().isEmpty() && !name.getText().isEmpty()
                && !password.getText().isEmpty()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(accountsAndPasswords))) {
                String line = reader.readLine();
                boolean userExist = false;

                while (line != null) {
                    String[] fields = line.split(",");
                    if (fields[1].equalsIgnoreCase(username.getText().toUpperCase())) {
                        userExist = true;
                    }
                    line = reader.readLine();
                }
                if (!userExist) {
                    try (FileWriter fileWriter = new FileWriter(
                            "Data/DataFiles/accountsAndPasswords.txt", true)) {
                        // Jumps to next line
                        fileWriter.write("\n");
                        // Writes the object as a string using toDatabaseFormat()
                        fileWriter.write(name.getText() + "," + username.getText()
                                + "," + password.getText());
                        fileWriter.flush();
                        m.changeScene("fxmlLogin.fxml");
                        wrongUser.setText("Successfully added new user");
                    }
                } else {
                    wrongUser.setText("User already exists");
                }
            } catch (
                    IOException e) {
                e.printStackTrace();
            }
        } else {
            wrongUser.setText("Please fill all fields!");
        }
    }
}