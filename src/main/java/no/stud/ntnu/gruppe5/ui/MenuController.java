package no.stud.ntnu.gruppe5.ui;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *  Controller class for Main Menu.
 */
public class MenuController implements Initializable {


    @FXML
    private ImageView menuBg1;
    @FXML
    private ImageView menuBg2;
    @FXML
    private ImageView money1;
    @FXML
    private ImageView money2;
    @FXML
    private ImageView cloud1;
    @FXML
    private ImageView cloud2;
    @FXML
    private ImageView cloud3;

    /**
     * Initializes the animation for the menu screen.
     *
     * @param location the location used to resolve relative paths for the root object
     * @param resourceBundle the resource bundle used to localize the root object
     */
    public void initialize(URL location, ResourceBundle resourceBundle) {
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(menuBg1);
        translate.setDuration(Duration.millis(3000));
        translate.setCycleCount(TranslateTransition.INDEFINITE);
        translate.setByX(-15);
        translate.setAutoReverse(true);
        translate.play();
        TranslateTransition translate2 = new TranslateTransition();
        translate2.setNode(menuBg2);
        translate2.setDuration(Duration.millis(3000));
        translate2.setCycleCount(TranslateTransition.INDEFINITE);
        translate2.setByX(-35);
        translate2.setAutoReverse(true);
        translate2.play();
        TranslateTransition translate3 = new TranslateTransition();
        translate3.setNode(money1);
        translate3.setDuration(Duration.millis(3000));
        translate3.setCycleCount(TranslateTransition.INDEFINITE);
        translate3.setByY(-5);
        TranslateTransition translate4 = new TranslateTransition();
        translate4.setByX(3);
        translate3.setAutoReverse(true);
        translate3.play();
        translate4.setNode(money2);
        translate4.setDuration(Duration.millis(3000));
        translate4.setCycleCount(TranslateTransition.INDEFINITE);
        translate4.setByY(-3);
        translate4.setByX(-3);
        translate4.setAutoReverse(true);
        translate4.play();
        TranslateTransition translate5 = new TranslateTransition();
        translate5.setNode(cloud1);
        translate5.setDuration(Duration.millis(6000));
        translate5.setCycleCount(TranslateTransition.INDEFINITE);
        translate5.setByX(-25);
        translate5.setAutoReverse(true);
        translate5.play();
        TranslateTransition translate6 = new TranslateTransition();
        translate6.setNode(cloud2);
        translate6.setDuration(Duration.millis(7000));
        translate6.setCycleCount(TranslateTransition.INDEFINITE);
        translate6.setByX(10);
        translate6.setAutoReverse(true);
        translate6.play();
        TranslateTransition translate7 = new TranslateTransition();
        translate7.setNode(cloud3);
        translate7.setDuration(Duration.millis(5000));
        translate7.setCycleCount(TranslateTransition.INDEFINITE);
        translate7.setByX(-15);
        translate7.setAutoReverse(true);
        translate7.play();
    }

    /**
     * Logs out the user and redirects to the login page using a JavaFX ActionEvent.
     *
     * @param event "Log out" button
     * @throws IOException Exception
     */
    public void userLogOut(ActionEvent event) throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.reset();
        m.start(new Stage());
    }

    public void settings() throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.openSettings(new Stage());
    }

    /**
     *  Displays about us page on a new window.
     *
     * @param event clickable button
     * @throws IOException Expection
     */
    public void programInfo(ActionEvent event) throws IOException {
        BorderPane borderPane = new BorderPane();
        borderPane.setPrefSize(300, 300);
        borderPane.setPadding(new Insets(10));

        Text version = new Text();
        version.setText("Version: Preview v1 \n \n Created by:");
        version.setFill(Color.WHITE);
        version.setTextAlignment(TextAlignment.CENTER);
        version.setFont(Font.font("Segue UI", 25));
        ImageView logo = new ImageView("/no/stud/ntnu/gruppe5/Media/gruppe5.png");
        VBox vbox = new VBox();
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(version, logo);
        borderPane.setCenter(vbox);
        Label text = new Label("""
                Attribution to icons used in the project:
                
                https://www.flaticon.com/free-icons/skyscraper      | Skyscraper icons created by itim2101    | Flaticon
                https://www.flaticon.com/free-icons/money           | Money icons created by Freepik          | Flaticon
                https://www.flaticon.com/free-icons/tax             | Tax icons created by Freepik            | Flaticon
                https://www.flaticon.com/free-icons/home-button     | Home button icons created by Freepik    | Flaticon
                https://www.flaticon.com/free-icons/info            | Info icons created by Freepik           | Flaticon
                https://www.flaticon.com/free-icons/logout          | Logout icons created by Pixel perfect   | Flaticon
                https://www.flaticon.com/free-icons/setting         | Setting icons created by Phoenix Group  | Flaticon
                https://www.flaticon.com/free-icons/moon            | Moon icons created by Good Ware         | Flaticon
        """);
        text.setTextFill(Color.WHITE);
        borderPane.setBottom(text);
        borderPane.setStyle("-fx-background-color: #4f4f4f");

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
        EconMeApplication m = new EconMeApplication();
        m.changeScene("fxmlMainMenu.fxml");
    }

    /**
     * Takes the user to Finance & Me.
     *
     * @param event clickable button
     * @throws IOException Exception
     */
    public void financeMe(ActionEvent event) throws IOException {
        EconMeApplication m = new EconMeApplication();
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
        EconMeApplication m = new EconMeApplication();
        m.reset();
        m.changeCommerce(new Stage());
    }

}
