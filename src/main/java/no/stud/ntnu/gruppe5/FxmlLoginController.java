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
        if(username.getText().toString().equals("admin") && password.getText().toString().equals("admin")) {
            wrongLogin.setText("Success!");

            m.changeScene("fxmlMainMenu.fxml");
        }

        else if(username.getText().isEmpty() && password.getText().isEmpty()) {
            wrongLogin.setText("Please enter user info.");
        }


        else {
            wrongLogin.setText("Wrong username or password!");
        }
    }
    public void createNewUser(ActionEvent event) throws IOException{
        Main m = new Main();
        m.changeScene("createNewUser.fxml");
    }

    public String setNewUser(ActionEvent actionEvent) {
        name.getText().toString();
        username.getText().toString();
        password.getText().toString();
        return null;
    }
}