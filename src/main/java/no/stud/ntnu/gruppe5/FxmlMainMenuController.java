package no.stud.ntnu.gruppe5;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.fxml.FXML;
import java.io.IOException;

public class FxmlMainMenuController{


    @FXML
    private Button logout;
    @FXML
    private Button about;
    private ImageView finance;


    public void userLogOut(ActionEvent event) throws IOException{
        Main m = new Main();
        m.changeScene("fxmlLogin2.fxml");
    }

    public void programInfo(ActionEvent event) throws IOException{
        Main m = new Main();
        m.changeScene("aboutPage.fxml");
    }

    public void userBack(ActionEvent event) throws IOException{
        Main m = new Main();
        m.changeScene("fxmlMainMenu.fxml");
    }

    public void financeMe(ActionEvent event) throws IOException{
        Main m = new Main();
        m.changeWindow("financeMe.fxml");
    }


}
