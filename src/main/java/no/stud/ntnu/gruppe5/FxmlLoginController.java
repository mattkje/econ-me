package no.stud.ntnu.gruppe5;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class FxmlLoginController implements Initializable {

    private AnchorPane rootPane;
    public void loginButton(ActionEvent actionEvent) throws IOException {
        FXMLLoader pane = new FXMLLoader(Main.class.getResource("fxmlMainMenu.fxml"));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}