package no.stud.ntnu.gruppe5.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.*;
import java.net.URL;
import java.util.Objects;

public class Main extends Application {

    private static Stage stg;
    private static Stage stg2;

    private static Scene mainScene;
    String cssFilePath = "/no/stud/ntnu/gruppe5/Themes/finance.css";

    String cssCommerce = "/no/stud/ntnu/gruppe5/Themes/finance.css";


    public static void setStyleSheet(String cssPath) {
        if (mainScene != null) {
            mainScene.getStylesheets().clear();
            mainScene.getStylesheets().add(cssPath);
        }
    }

    @Override
    public void start(Stage stage) throws IOException {
        stg = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/fxmlLogin.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 630, 720);
        stage.setTitle("Econ&Me");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.getIcons().add(new Image("/no/stud/ntnu/gruppe5/Media/icon.png"));
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/login.css")).toExternalForm());
        stage.show();
    }

    public void changeScene(String fxml) throws IOException{
        Parent pane = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/no/stud/ntnu/gruppe5/FXML/"+ fxml)));
        stg.getScene().setRoot(pane);
    }

    public void selectEdition(Stage stage) throws IOException{
        stg.close();
        stage = stg;
        FXMLLoader fxmlLoaderMain = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/FxmlMainMenu.fxml"));
        Scene scene = new Scene(fxmlLoaderMain.load(), 630, 720);
        stg.setScene(scene);
        stg.setResizable(false);
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/mainMenu.css")).toExternalForm());
        stg.getIcons().add(new Image("/no/stud/ntnu/gruppe5/Media/icon.png"));
        stg.show();
    }


    public void changeWindow(Stage stage) throws IOException{
        stg.close();
        stage = stg;
        FXMLLoader fxmlLoaderMain = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/financeMe.fxml"));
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
        FXMLLoader fxmlLoaderMain = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/commerceMe.fxml"));
        Scene scene = new Scene(fxmlLoaderMain.load(), 630, 720);
        stg.setHeight(750);
        stg.setMinHeight(750);
        stg.setWidth(1280);
        stg.setMinWidth(1280);
        stg.setScene(scene);
        stg.setResizable(true);
        URL url = getClass().getClassLoader().getResource("no/stud/ntnu/gruppe5/Themes/commerceTheme.txt");
        if (url != null) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()))) {
                cssCommerce = reader.readLine();
                scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource(cssCommerce)).toExternalForm());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        stg.getIcons().add(new Image("/no/stud/ntnu/gruppe5/Media/icon.png"));
        stg.show();
    }


    public void openSettings(Stage stage) throws IOException{
        FXMLLoader fxmlLoaderMain = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/settings.fxml"));
        Scene scene = new Scene(fxmlLoaderMain.load(), 630, 720);
        stage.setResizable(false);
        stage.setScene(scene);
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/settings.css")).toExternalForm());
        stage.getIcons().add(new Image("/no/stud/ntnu/gruppe5/Media/icon.png"));
        stage.show();
    }

    public void reset(){
        stg.close();
    }

    public static void main(String[] args) {
        launch();
    }



}