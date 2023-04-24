package no.stud.ntnu.gruppe5.ui;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import no.stud.ntnu.gruppe5.logic.Database;
import no.stud.ntnu.gruppe5.logic.Transaction;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class FxmlSettingsController implements Initializable {

    public void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    private ComboBox<String> themeComboBox;

    @FXML
    private ComboBox<String> commerce;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        themeComboBox.getItems().addAll("Green", "Blue", "Red", "Yellow");
        commerce.getItems().addAll("Blue", "Gray");
    }

    @FXML
    private void handleSaveButton() {
        String selectedTheme = themeComboBox.getSelectionModel().getSelectedItem();
        String themePath;
        switch (selectedTheme) {
            case "Green":
                themePath = "/no/stud/ntnu/gruppe5/Themes/finance.css";
                break;
            case "Blue":
                themePath = "/no/stud/ntnu/gruppe5/Themes/financeBlue.css";
                break;
            case "Red":
                themePath = "/no/stud/ntnu/gruppe5/Themes/financeRed.css";
                break;
            case "Yellow":
                themePath = "/no/stud/ntnu/gruppe5/Themes/financeYellow.css";
                break;
            default:
                themePath = "/no/stud/ntnu/gruppe5/Themes/finance.css"; // default to green
                break;
        }

        try {
            FileWriter writer = new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/Themes/theme.txt");
            writer.write(themePath);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Platform.exit();
    }

    @FXML
    private void handleSaveButton2() {
        String selectedTheme = commerce.getSelectionModel().getSelectedItem();
        String themePath;
        switch (selectedTheme) {
            case "Blue":
                themePath = "/no/stud/ntnu/gruppe5/Themes/commerce.css";
                break;
            case "Gray":
                themePath = "/no/stud/ntnu/gruppe5/Themes/commerceGray.css";
                break;
            default:
                themePath = "/no/stud/ntnu/gruppe5/Themes/commerce.css"; // default to blue
                break;
        }

        try {
            FileWriter writer = new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/Themes/commerceTheme.txt");
            writer.write(themePath);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Platform.exit();
    }


    @FXML
    private TextField currencyTextField;

    @FXML
    private void setCurrency(){
        String currency = currencyTextField.getText();
        if (currencyTextField.getText().isEmpty()) {
            currency = "NOK";
        } else {
            Database database = new Database("currency");
            try {
                database.writeCurrencyToFile(currency);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
