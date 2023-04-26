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

public class MainUI extends Application {

    private static Stage stg;

    String cssFilePath = "/Data/Themes/finance.css";

    String cssCommerce = "/Data/Themes/finance.css";

    String icon = "/no/stud/ntnu/gruppe5/Media/icon.png";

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

    public void changeScene(String fxml) throws IOException{
        Parent pane = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/no/stud/ntnu/gruppe5/FXML/"+ fxml)));
        stg.getScene().setRoot(pane);
    }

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
        URL url = getClass().getClassLoader().getResource("Data/Themes/theme.txt");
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


    public void openSettings(Stage stage) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("/no/stud/ntnu/gruppe5/FXML/settings.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 630, 720);
        stage.setResizable(false);
        stage.setScene(scene);
        scene.getStylesheets().add(Objects.requireNonNull(this.getClass().getResource("/no/stud/ntnu/gruppe5/Themes/settings.css")).toExternalForm());
        stage.getIcons().add(new Image(icon));
        stage.show();
    }

    public void reset(){
        stg.close();
    }

    public static void main(String[] args) {
        launch();
    }



}