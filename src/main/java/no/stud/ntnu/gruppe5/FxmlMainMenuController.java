package no.stud.ntnu.gruppe5;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.fxml.FXML;
import javafx.stage.Stage;

import java.io.IOException;

public class FxmlMainMenuController{


    @FXML
    private Button logout;
    @FXML
    private Button about;
    private ImageView finance;

    /**
     * Logs out the user and redirects to the login page using a JavaFX ActionEvent.
     * @param event "Log out" button
     * @throws IOException
     */
    public void userLogOut(ActionEvent event) throws IOException{
        Main m = new Main();
        m.reset();
        m.start(new Stage());
    }

    /**
     * Redirects to the about page using a JavaFX ActionEvent.
     * @param event "About" button
     * @throws IOException
     */
    public void programInfo(ActionEvent event) throws IOException{
        Main m = new Main();
        m.changeScene("aboutPage.fxml");
    }

    /**
     * Redirects to the main menu page using a JavaFX ActionEvent.
     * @param event "Back" button
     * @throws IOException
     */
    public void userBack(ActionEvent event) throws IOException{
        Main m = new Main();
        m.changeScene("fxmlMainMenu.fxml");
    }

    public void financeMe(ActionEvent event) throws IOException{
        Main m = new Main();
        m.reset();
        m.changeWindow(new Stage());
    }


    public void commerceMe(ActionEvent event) throws IOException {
        Main m = new Main();
        m.reset();
        m.changeCommerce(new Stage());
    }
}
