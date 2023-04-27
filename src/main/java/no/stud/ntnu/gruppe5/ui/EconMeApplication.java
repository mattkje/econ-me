package no.stud.ntnu.gruppe5.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;

/**
 * EconMeApplication is a JavaFX application that serves as the user interface for Econ&Me,
 * a finance and commerce management software. It contains methods for changing
 * the scene, opening new stages, and setting stylesheets for different themes.
 */
public class EconMeApplication extends Application {

    private static Stage stg;

    String cssFilePath = "/Data/Themes/finance.css";

    String cssCommerce = "/Data/Themes/finance.css";

    String icon = "/no/stud/ntnu/gruppe5/Media/icon.png";

    /**
     *
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     * Applications may create other stages, if needed, but they will not be
     * primary stages.
     * @throws IOException Exception
     */
    @Override
    public void start(Stage stage) throws IOException {
        stg = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/fxmlLogin.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 630, 720);
        stage.setTitle("Econ&Me");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.getIcons().add(new Image(icon));
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/login.css")).toExternalForm());
        stage.show();
    }

    /**
     * This method changes the fxml file in the same scene.
     * @param fxml name of the requested fxml file.
     * @throws IOException Exception
     */
    public void changeScene(String fxml) throws IOException{
        Parent pane = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/no/stud/ntnu/gruppe5/FXML/"+ fxml)));
        stg.getScene().setRoot(pane);
    }

    /**
     * This method creates a new stage for the main menu.
     * @param stage New stage for the main menu.
     * @throws IOException Exception
     */
    public void selectEdition(Stage stage) throws IOException{
        stg.close();
        stg = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/fxmlMainMenu.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 630, 720);
        stage.setScene(scene);
        stage.setResizable(false);
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/mainMenu.css")).toExternalForm());
        stage.getIcons().add(new Image(icon));
        stage.show();
    }

    /**
     * This method creates a new stage for finance&Me
     * @param stage New stage for finance&Me.
     * @throws IOException Exception
     */
    public void changeWindow(Stage stage) throws IOException{
        stg.close();
        stg = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/financeMe.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 630, 720);
        stage.setHeight(750);
        stage.setMinHeight(750);
        stage.setWidth(1280);
        stage.setMinWidth(1280);
        stage.setScene(scene);
        stage.setResizable(true);
        File file = new File("Data/Themes/theme.txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            cssFilePath = reader.readLine();
            scene.getStylesheets().add(Objects.requireNonNull(cssFilePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
        stage.getIcons().add(new Image(icon));
        stage.show();
    }

    /**
     * This method creates a new stage for commerce&Me.
     * @param stage New stage for commerce&Me.
     * @throws IOException Exception
     */
    public void changeCommerce(Stage stage) throws IOException{
        stg.close();
        stg = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/commerceMe.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 630, 720);
        stage.setHeight(750);
        stage.setMinHeight(750);
        stage.setWidth(1280);
        stage.setMinWidth(1280);
        stage.setScene(scene);
        stage.setResizable(true);
        File file = new File("Data/Themes/commerceTheme.txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            cssCommerce = reader.readLine();
            scene.getStylesheets().add(Objects.requireNonNull(cssCommerce));
        } catch (IOException e) {
            e.printStackTrace();
        }
        stage.getIcons().add(new Image(icon));
        stage.show();
    }

    /**
     * This method creates a new stage for settings.
     * @param stage New stage for settings.
     * @throws IOException Exception
     */
    public void openSettings(Stage stage) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/settings.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 630, 720);
        stage.setResizable(false);
        stage.setScene(scene);
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/settings.css")).toExternalForm());
        stage.getIcons().add(new Image(icon));
        stage.show();
    }

    /**
     * This method will close the current stage.
     */
    public void reset(){
        stg.close();
    }

    /**
     * This method will launch the GUI.
     * @param args an array of command-line arguments for the application.
     */
    public static void main(String[] args) {
        launch();
    }



}