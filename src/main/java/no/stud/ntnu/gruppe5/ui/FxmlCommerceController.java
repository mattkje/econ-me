package no.stud.ntnu.gruppe5.ui;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.stage.Stage;
import no.stud.ntnu.gruppe5.Main;

/**
 *  Controller clas for fxmlCommerceMe.
 */
public class FxmlCommerceController implements Initializable {

  /**
   * Allows for logging out of the application.
   *
   * @param event event
   * @throws IOException expection
   */
  public void logOut(ActionEvent event) throws IOException {
    Main m = new Main();
    m.reset();
    m.start(new Stage());
  }

  /**
   * Initializes controller.
   *
   * @param url ulrl
   * @param resourceBundle resourceBundle
   */
  @Override
  public void initialize(URL url, ResourceBundle resourceBundle) {

  }

}
