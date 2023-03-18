package no.stud.ntnu.gruppe5;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    private static Stage stg;

    @Override
    public void start(Stage stage) throws IOException {
        stg = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("fxmlLogin2.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 405);
        stage.setTitle("Econ&Me");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public void changeScene(String fxml) throws IOException{
        Parent pane = FXMLLoader.load(getClass().getResource(fxml));
        stg.getScene().setRoot(pane);
    }

    public void selectEdition(String fxml) throws IOException{
        Parent pane = FXMLLoader.load(getClass().getResource(fxml));
        stg.setHeight(720);
        stg.setWidth(630);
        stg.getScene().setRoot(pane);
        stg.setResizable(false);
    }

    public void reset(){
        stg.close();
    }

    public void changeWindow(String fxml) throws IOException{
        Parent pane = FXMLLoader.load(getClass().getResource(fxml));
        stg.setHeight(720);
        stg.setMinHeight(630);
        stg.setWidth(1280);
        stg.setMinWidth(1000);
        stg.getScene().setRoot(pane);
        stg.setResizable(true);
    }


    public static void main(String[] args) {
        launch();
    }
}