package no.stud.ntnu.gruppe5.ui;

        import javafx.event.ActionEvent;
        import javafx.fxml.Initializable;
        import javafx.stage.Stage;
        import no.stud.ntnu.gruppe5.Main;

        import java.io.IOException;
        import java.net.URL;
        import java.util.ResourceBundle;

public class FxmlCommerceController implements Initializable {

    public void logOut(ActionEvent event) throws IOException {
        Main m = new Main();
        m.reset();
        m.start(new Stage());
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){

    }

}
