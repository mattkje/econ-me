package no.stud.ntnu.gruppe5.ui;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import no.stud.ntnu.gruppe5.logic.Database;

/**
 * Represents the controller for the functions of the Settings UI. Allows for changing
 * color and change the currency of the application. This class implements from "Initializable"
 * which allows the code in the initialize method to be run when called.
 */
public class SettingsController implements Initializable {

    private static final Logger logger = Logger.getLogger(SettingsController.class.getName());
    private static final String ERROR_MESSAGE = "An error has occurred";

    private static final String THEMES = "/no/stud/ntnu/gruppe5/Themes/";

    private static final String ACCOUNTS_AND_PASSWORDS = "Data/DataFiles/accountsAndPasswords.txt";

    /**
     * This method closes the window for Settings by closing its stage.
     *
     * @param event an event that is triggered when the back button in SettingsFXML is pressed
     */
    public void back(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    Database activeAccount = new Database("Data/DataFiles/activeAccount.txt");

    @FXML
    private ComboBox<String> themeComboBox;

    @FXML
    private ComboBox<String> commerce;
    @FXML
    private Label credentialsFullName;
    @FXML
    private Label credentialsUsername;

    /**
     * This method inherits the initialize method of the initializable class. It adds all
     * the different themes of the application to a box for the user to choose from
     *
     * @param location The location of the FXML file
     * @param resources The resources associated with the FXML file
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        themeComboBox.getItems().addAll("Green", "Blue", "Red", "Yellow", "Pink");
        commerce.getItems().addAll("Blue", "Gray");
        credentialsFullName.setText(activeAccount.readAccountsAndPasswords().get(0));
        credentialsUsername.setText(activeAccount.readAccountsAndPasswords().get(1));
    }

    @FXML
    private Label noTheme;

    /**
     * This method takes care of saving the theme that the user has chosen from the settings.
     * It is activated whenever the save button of the Finance&Me theme is chosen.
     * When the user has chosen one of the colors in the ComboBox it is saved in the database so that
     * the program opens with the theme chosen.
     */
    @FXML
    private void handleSaveButton() {
        String selectedTheme = themeComboBox.getSelectionModel().getSelectedItem();
        if(selectedTheme == null){
            noTheme.setText("No theme selected");
        }else{
            String themePath = switch (selectedTheme) {
                case "Green" -> THEMES + "finance.css";
                case "Blue" -> THEMES + "financeBlue.css";
                case "Red" -> THEMES + "financeRed.css";
                case "Yellow" -> THEMES + "financeYellow.css";
                case "Pink" -> THEMES + "financePink.css";
                default -> "";
            };

            try (FileWriter writer = new FileWriter("Data/Themes/theme.txt")) {
                writer.write(themePath);
            } catch (IOException e) {
                e.printStackTrace();
            }
            Platform.exit();
        }

    }

    /**
     * This method takes care of saving the theme that the user has chosen from the settings.
     * It is activated whenever the save button of the Commerce&Me theme is chosen.
     * When the user has chosen one of the colors in the ComboBox it is saved in the database so that
     * the program opens with the theme chosen.
     */
    @FXML
    private void handleSaveButton2() {
        String selectedTheme = commerce.getSelectionModel().getSelectedItem();
        if(selectedTheme == null){
            noTheme.setText("No theme selected");
        }else {
            String themePath = switch (selectedTheme) {
                case "Blue" -> THEMES + "commerce.css";
                case "Gray" -> THEMES + "commerceGray.css";
                default -> "";
            };

            try (FileWriter writer = new FileWriter("Data/Themes/commerceTheme.txt")) {
                writer.write(themePath);
            } catch (IOException e) {
                e.printStackTrace();
            }
            Platform.exit();
        }
    }

    @FXML
    private TextField currencyTextField;

    /**
     * This lets the user change the currency of the application by entering a String into
     * a TextField. This currency will then be used throughout the application.
     */
    @FXML
    private void setCurrency() {
        String currency = currencyTextField.getText();
        Database database = new Database("currency");
        try {
            database.writeCurrencyToFile(currency);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "An error has occurred", e);
            e.printStackTrace();
        }
    }

    @FXML
    private TextField changeOldPassword;
    @FXML
    private TextField changeNewPassword;
    @FXML
    private TextField changeRepeatPassword;

    @FXML
    private void changePassword() {
        StringBuilder newAccounts = new StringBuilder();
        if(activeAccount.readAccountsAndPasswords().get(2).equals(changeOldPassword.getText()) &&
            (changeNewPassword.getText().equals(changeRepeatPassword.getText()))){
            activeAccount.changePassword(changeNewPassword.getText());
            try(BufferedReader reader = new BufferedReader(new FileReader(ACCOUNTS_AND_PASSWORDS))) {
                String line = reader.readLine();
                while(line != null){
                    String[] info = line.split(",");
                    if(!info[0].equals(activeAccount.readAccountsAndPasswords().get(0)) &&
                        !info[1].equals(activeAccount.readAccountsAndPasswords().get(1)) &&
                        !info[2].equals(activeAccount.readAccountsAndPasswords().get(2))){
                        newAccounts.append(line).append("\n");
                        }
                    line = reader.readLine();
                    }

                } catch (IOException e) {
                logger.log(Level.SEVERE, ERROR_MESSAGE, e);
                e.printStackTrace();
            }
        }
        try(FileWriter writer = new FileWriter(ACCOUNTS_AND_PASSWORDS, false)) {
            writer.write(newAccounts.toString());
            writer.write(activeAccount.readAccountsAndPasswords().get(0)+"," +
                activeAccount.readAccountsAndPasswords().get(1)+"," +
                activeAccount.readAccountsAndPasswords().get(2));
        } catch (IOException e) {
            logger.log(Level.SEVERE, ERROR_MESSAGE, e);
            e.printStackTrace();
        }
    }

    @FXML
    private void deleteUser(ActionEvent event) throws IOException {
        StringBuilder newAccounts = new StringBuilder();
        activeAccount.changePassword(changeNewPassword.getText());
        try(BufferedReader reader = new BufferedReader(new FileReader(ACCOUNTS_AND_PASSWORDS))) {
            String line = reader.readLine();
            while(line != null){
                String[] info = line.split(",");
                if(!info[0].equals(activeAccount.readAccountsAndPasswords().get(0)) &&
                    !info[1].equals(activeAccount.readAccountsAndPasswords().get(1)) &&
                    !info[2].equals(activeAccount.readAccountsAndPasswords().get(2))){
                    newAccounts.append(line).append("\n");
                }
                line = reader.readLine();
            }

            } catch (IOException e) {
                logger.log(Level.SEVERE, ERROR_MESSAGE, e);
                e.printStackTrace();
            }
        try(FileWriter writer = new FileWriter(ACCOUNTS_AND_PASSWORDS, false)) {
            String newAccount = newAccounts.toString();
            newAccount = newAccount.substring(0, newAccount.length() - 1);
            writer.write(newAccount);
        } catch (IOException e) {
            logger.log(Level.SEVERE, ERROR_MESSAGE, e);
            e.printStackTrace();
        }
        EconMeApplication m = new EconMeApplication();
        m.reset();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
        m.start(new Stage());
    }


}

