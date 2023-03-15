package no.stud.ntnu.gruppe5;

import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.util.Duration;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class FxmlLoginController implements Initializable {

    @FXML
    private ImageView econTitle;
    @FXML
    private Button button;
    @FXML
    private Label wrongLogin;
    @FXML
    private TextField username;
    @FXML
    private PasswordField password;
    @FXML
    private TextField name;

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

    }

    public void userLogin(ActionEvent event) throws IOException{
        checkLogin();
    }

    private void checkLogin() throws IOException {
        Main m = new Main();


        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("src/main/java/no/stud/ntnu/gruppe5/databases/accountsAndPasswords.txt"));
            String line = reader.readLine();
            boolean userExist = false;

            while (line != null) {
                String[] fields = line.split(",");
                if (fields[1].equals(username.getText())) {
                    userExist = true;
                    if (fields[2].equals(password.getText())) {
                        m.changeScene("fxmlMainMenu.fxml");
                        break;

                    } else {
                        //Wrong password
                        wrongLogin.setText("Wrong password!");
                    }
                }
                // Reads next line of text from an input source
                line = reader.readLine();
            }
            reader.close();
            if(!userExist){
                // Informs the user that it is not an account
                wrongLogin.setText("User does not exist");
            }
        } catch(
                IOException e) {
            e.printStackTrace();

        }

    }


    public void createNewUser(ActionEvent event) throws IOException{
        Main m = new Main();
        m.changeScene("createNewUser.fxml");
    }



    public String setNewUser(ActionEvent actionEvent) {
        String nm = name.getText().toString();
        String usr = username.getText().toString();
        String pwd = password.getText().toString();
        return nm+","+usr+","+pwd;
    }

    public String getFullName(ActionEvent actionEvent) {
        String nm = name.getText().toString();
        return nm;
    }
}