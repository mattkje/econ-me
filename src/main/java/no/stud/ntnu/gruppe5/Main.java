package no.stud.ntnu.gruppe5;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import no.stud.ntnu.gruppe5.ui.FxmlSettingsController;

import java.io.*;
import java.net.URL;
import java.util.Objects;

public class Main extends Application {

    private static Stage stg;

    private static Scene mainScene;
    String cssFilePath = "/no/stud/ntnu/gruppe5/Themes/finance.css";

    public static void setStyleSheet(String cssPath) {
        if (mainScene != null) {
            mainScene.getStylesheets().clear();
            mainScene.getStylesheets().add(cssPath);
        }
    }

    @Override
    public void start(Stage stage) throws IOException {
        stg = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/no/stud/ntnu/gruppe5/FXML/fxmlLogin2.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 630, 720);
        stage.setTitle("Econ&Me");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.getIcons().add(new Image("/no/stud/ntnu/gruppe5/Media/icon.png"));
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/mainMenu.css")).toExternalForm());
        stage.show();
    }

    public void changeScene(String fxml) throws IOException{
        Parent pane = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/no/stud/ntnu/gruppe5/FXML/"+ fxml)));
        stg.getScene().setRoot(pane);
    }

    public void selectEdition(String fxml) throws IOException{
        Parent pane = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/no/stud/ntnu/gruppe5/FXML/" + fxml)));
        stg.setHeight(720);
        stg.setWidth(630);
        stg.getScene().setRoot(pane);
        stg.setResizable(false);
    }


    public void changeWindow(Stage stage) throws IOException{
        stg.close();
        stage = stg;
        FXMLLoader fxmlLoaderMain = new FXMLLoader(Main.class.getResource("/no/stud/ntnu/gruppe5/FXML/financeMe.fxml"));
        Scene scene = new Scene(fxmlLoaderMain.load(), 630, 720);
        stg.setHeight(750);
        stg.setMinHeight(750);
        stg.setWidth(1280);
        stg.setMinWidth(1280);
        stg.setScene(scene);
        stg.setResizable(true);
        URL url = getClass().getClassLoader().getResource("no/stud/ntnu/gruppe5/Themes/theme.txt");
        if (url != null) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()))) {
                cssFilePath = reader.readLine();
                scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource(cssFilePath)).toExternalForm());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        stg.getIcons().add(new Image("/no/stud/ntnu/gruppe5/Media/icon.png"));
        stg.show();
    }

    public void changeCommerce(Stage stage) throws IOException{
        stg.close();
        stage = stg;
        FXMLLoader fxmlLoaderMain = new FXMLLoader(Main.class.getResource("/no/stud/ntnu/gruppe5/FXML/commerceMe.fxml"));
        Scene scene = new Scene(fxmlLoaderMain.load(), 630, 720);
        stg.setHeight(750);
        stg.setMinHeight(750);
        stg.setWidth(1280);
        stg.setMinWidth(1280);
        stg.setScene(scene);
        stg.setResizable(true);
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/commerce.css")).toExternalForm());
        stg.getIcons().add(new Image("/no/stud/ntnu/gruppe5/Media/icon.png"));
        stg.show();
    }


    public void openSettings(Stage stage) throws IOException{
        FXMLLoader fxmlLoaderMain = new FXMLLoader(Main.class.getResource("/no/stud/ntnu/gruppe5/FXML/settings.fxml"));
        Scene scene = new Scene(fxmlLoaderMain.load(), 630, 720);
        stage.setResizable(false);
        stage.setScene(scene);
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/finance.css")).toExternalForm());
        stage.getIcons().add(new Image("/no/stud/ntnu/gruppe5/Media/icon.png"));
        stage.show();
    }

    public void reset(){
        stg.close();
    }

    public static void main(String[] args) {
        launch();
    }

    public void initialize() {
        // Read the saved CSS file path from the text file, if it exists

    }


}