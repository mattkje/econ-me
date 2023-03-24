package no.stud.ntnu.gruppe5.ui;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;
import javafx.fxml.FXML;
import javafx.stage.Modality;
import javafx.stage.*;
import no.stud.ntnu.gruppe5.Main;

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
        Label secondLabel = new Label("I'm a Label on new Window");

        StackPane secondaryLayout = new StackPane();
        secondaryLayout.getChildren().add(secondLabel);

        Scene secondScene = new Scene(secondaryLayout, 230, 100);

        // New window (Stage)
        Stage newWindow = new Stage();
        newWindow.setTitle("Second Stage");
        newWindow.setScene(secondScene);

        // Specifies the modality for new window.
        newWindow.initModality(Modality.WINDOW_MODAL);

        // Specifies the owner Window (parent) for new window
        //newWindow.initOwner(event);

        // Set position of second window, related to primary window.
        //newWindow.setX(primaryStage.getX() + 200);
        //newWindow.setY(primaryStage.getY() + 100);

        newWindow.show();

    }

    public void programInfo2(ActionEvent event) throws IOException{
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
