package no.stud.ntnu.gruppe5.ui;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import no.stud.ntnu.gruppe5.Main;

/**
 *  Controller class for Main Menu.
 */
public class FxmlMainMenuController {


    @FXML
    private Button logout;
    @FXML
    private Button about;
    private ImageView finance;

    /**
     * Logs out the user and redirects to the login page using a JavaFX ActionEvent.
     *
     * @param event "Log out" button
     * @throws IOException Exception
     */
    public void userLogOut(ActionEvent event) throws IOException {
        Main m = new Main();
        m.reset();
        m.start(new Stage());
    }

    public void settings(ActionEvent event) throws IOException {
        Main m = new Main();
        m.openSettings(new Stage());
    }

    /**
     *  Displays about us page on new window.
     *
     * @param event clickable button
     * @throws IOException Expection
     */
    public void programInfo(ActionEvent event) throws IOException {
        BorderPane borderPane = new BorderPane();
        borderPane.setPrefSize(300, 300);
        borderPane.setPadding(new Insets(10));

        Text version = new Text();
        version.setText("Version: Alpha 1 \n By: Gruppe 5");
        borderPane.setCenter(version);

        // Create a new Scene with the GridPane as the root node
        Scene scene = new Scene(borderPane);

        // Create a new Stage to hold the Scene
        Stage popupStage = new Stage();
        popupStage.setScene(scene);

        // Set the title of the Stage and show it
        popupStage.setTitle("About");
        popupStage.show();
    }

    /**
     * Redirects to the main menu page using a JavaFX ActionEvent.
     *
     * @param event "Back" button
     * @throws IOException Exception
     */
    public void userBack(ActionEvent event) throws IOException {
        Main m = new Main();
        m.changeScene("fxmlMainMenu.fxml");
    }

    /**
     * Takes the user to Finance & Me.
     *
     * @param event clickable button
     * @throws IOException Exception
     */
    public void financeMe(ActionEvent event) throws IOException {
        Main m = new Main();
        m.reset();
        m.changeWindow(new Stage());
    }

    /**
     *  Takes the user to Commercce & me.
     *
     * @param event Clickable button
     * @throws IOException Exception
     */
    public void commerceMe(ActionEvent event) throws IOException {
        Main m = new Main();
        m.reset();
        m.changeCommerce(new Stage());
    }

}
