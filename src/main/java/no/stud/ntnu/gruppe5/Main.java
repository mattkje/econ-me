package no.stud.ntnu.gruppe5;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Main extends Application {

    private static Stage stg;

    @Override
    public void start(Stage stage) throws IOException {
        stg = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/no/stud/ntnu/gruppe5/FXML/fxmlLogin2.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 630, 720);
        stage.setTitle("Econ&Me");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.getIcons().add(new Image("/no/stud/ntnu/gruppe5/Media/icon.png"));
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
        FXMLLoader fxmlLoaderMain = new FXMLLoader(Main.class.getResource("/no/stud/ntnu/gruppe5/FXML/financeMe.fxml"));
        Scene scene = new Scene(fxmlLoaderMain.load(), 630, 720);
        stage.setHeight(750);
        stage.setMinHeight(750);
        stage.setWidth(1280);
        stage.setMinWidth(1280);
        stage.setScene(scene);
        stage.setResizable(true);
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/finance.css")).toExternalForm());
        stage.show();
    }

    public void changeCommerce(Stage stage) throws IOException{
        stg.close();
        FXMLLoader fxmlLoaderMain = new FXMLLoader(Main.class.getResource("/no/stud/ntnu/gruppe5/FXML/commerceMe.fxml"));
        Scene scene = new Scene(fxmlLoaderMain.load(), 630, 720);
        stage.setHeight(750);
        stage.setMinHeight(750);
        stage.setWidth(1280);
        stage.setMinWidth(1280);
        stage.setScene(scene);
        stage.setResizable(true);
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/commerce.css")).toExternalForm());
        stage.show();
    }

    public void reset(){
        stg.close();
    }

    public static void main(String[] args) {
        launch();
    }
}