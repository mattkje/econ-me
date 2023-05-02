package no.stud.ntnu.gruppe5.ui;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.animation.Animation;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.StackedBarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import no.stud.ntnu.gruppe5.logic.*;


/**
 * Controller class for all commerce&me related tabs. Each section is under the same java file
 * This includes: Overview, Transactions and Budget.
 */
public class CommerceController implements Initializable {
    // ObservableList to populate table in transaction tab
    private ObservableList<Transaction> observableList;

    private static final Logger logger = Logger.getLogger(CommerceController.class.getName());

    private static final String ERROR_MESSAGE = "An error has occurred";

    //
    ZonedDateTime dateFocus;
    //
    ZonedDateTime today;

    @FXML
    private Text year;

    @FXML
    private Text month;

    @FXML
    private FlowPane calendar;

    @FXML
    private TextField searchParameter;

    @FXML
    private StackedBarChart<String, Double> editBudgetGraph;





    /**
     * Lets the user log out of the application.
     *
     * @throws IOException Expection
     */
    public void logOut() throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.reset();
        m.start(new Stage());
    }

    public void settings() throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.openSettings(new Stage());
    }

    public void mainMenu() throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.reset();
        m.start(new Stage());
        m.selectEdition(new Stage());
    }


    @FXML
    private Label currency1;
    @FXML
    private Label currency2;
    @FXML
    private Label currency3;
    @FXML
    private Label currency4;
    @FXML
    private Label currency5;
    @FXML
    private Label currency6;
    @FXML
    private Label currency7;
    @FXML
    private Label currency8;
    @FXML
    private Label currency9;
    @FXML
    private Label currency10;
    @FXML
    private Label currency11;
    @FXML
    private Label currency12;
    @FXML
    private Label currency13;
    @FXML
    private Label currency14;
    @FXML
    private Label currency15;
    @FXML
    private Label currency16;
    @FXML
    private Label currency17;
    @FXML
    private Label currency18;
    @FXML
    private Label currency19;
    @FXML
    private Label currency20;
    @FXML
    private Label currency21;
    @FXML
    private Label currency22;
    @FXML
    private Label currency23;
    @FXML
    private Label currency24;
    @FXML
    private Label currency25;
    @FXML
    private Label currency26;
    @FXML
    private Label currency27;
    @FXML
    private Label currency28;
    @FXML
    private Label currency29;
    @FXML
    private Label currency30;
    @FXML
    private Label currency31;
    @FXML
    private Label currency32;
    @FXML
    private Label currency33;
    @FXML
    private Label currency34;
    @FXML
    private Label currency35;
    @FXML
    private Label currency36;

    private static final String DATE_PROMPT_LABEL = "Date:";
    private static final String DATE_PROMPT_TEXT = "Date";
    private static final String DESCRIPTION_PROMPT_LABEL = "Description:";

    private static final String DESCRIPTION_PROMPT_TEXT = "Description";
    private static final String SUBMIT = "Submit";

    private static final String ALL_FILLED = "All fields must be filled";

    private static final String COMMERCE_TRANSACTIONS = "commerceTransactions";

    /**
     * This method reads the contents of currency.txt form the "Data/DataFiles" directory
     * and sets its content as the text for 36 currency lables
     *
     * @throws IOException if an I/O error occurs while reading the file
     */
    public void setCurrency() throws IOException{
        Path filePath = Path.of("Data/DataFiles/currency.txt");
        byte[] fileBytes = Files.readAllBytes(filePath);
        String currencyAsString = new String(fileBytes);
        currency1.setText(currencyAsString);
        currency2.setText(currencyAsString);
        currency3.setText(currencyAsString);
        currency4.setText(currencyAsString);
        currency5.setText(currencyAsString);
        currency6.setText(currencyAsString);
        currency7.setText(currencyAsString);
        currency8.setText(currencyAsString);
        currency9.setText(currencyAsString);
        currency10.setText(currencyAsString);
        currency11.setText(currencyAsString);
        currency12.setText(currencyAsString);
        currency13.setText(currencyAsString);
        currency14.setText(currencyAsString);
        currency15.setText(currencyAsString);
        currency16.setText(currencyAsString);
        currency17.setText(currencyAsString);
        currency18.setText(currencyAsString);
        currency19.setText(currencyAsString);
        currency20.setText(currencyAsString);
        currency21.setText(currencyAsString);
        currency22.setText(currencyAsString);
        currency23.setText(currencyAsString);
        currency24.setText(currencyAsString);
        currency25.setText(currencyAsString);
        currency26.setText(currencyAsString);
        currency27.setText(currencyAsString);
        currency28.setText(currencyAsString);
        currency29.setText(currencyAsString);
        currency30.setText(currencyAsString);
        currency31.setText(currencyAsString);
        currency32.setText(currencyAsString);
        currency33.setText(currencyAsString);
        currency34.setText(currencyAsString);
        currency35.setText(currencyAsString);
        currency36.setText(currencyAsString);
    }


    /**
     * Allows the user to add income to the transactionList.
     * This represents both the popup-window and the action that adds it to the txt database and list
     *
     * @throws IOException Exception
     */
    public void addIncome() throws IOException {
        // Create a GridPane to hold the controls
        GridPane gridPane = new GridPane();
        // Width: 350 px Height: 300 px
        gridPane.setPrefSize(350, 300);


        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(10));

        //Add an error message
        Label errorMessage = new Label();
        errorMessage.setText("");
        errorMessage.setTextFill(Color.color(1, 0, 0));
        gridPane.add(errorMessage, 1, 0);

        // Add a DatePicker
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText(DATE_PROMPT_TEXT);
        datePicker.setEditable(false);
        gridPane.add(new Label(DATE_PROMPT_LABEL), 0, 1);
        gridPane.add(datePicker, 1, 1);

        // Add a TextField for description
        TextField descriptionTextField = new TextField();
        descriptionTextField.setPromptText(DESCRIPTION_PROMPT_TEXT);
        gridPane.add(new Label(DESCRIPTION_PROMPT_LABEL), 0, 2);
        gridPane.add(descriptionTextField, 1, 2);

        // Add a DoubleField for amount.
        DoubleField amountDoubleField = new DoubleField();
        gridPane.add(new Label("Amount:"), 0, 3);
        gridPane.add(amountDoubleField, 1, 3);

        // Add a ChoiceBox for category
        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.getItems().addAll("Gross Profit", "Costs of Goods Sold", "Revenue");
        comboBox.setPromptText("Select Category");
        gridPane.add(new Label("Category:"), 0, 4);
        gridPane.add(comboBox, 1, 4);

        // Add a TextField for sender
        TextField senderTextField = new TextField();
        senderTextField.setPromptText("Sender");
        gridPane.add(new Label("Sender:"), 0, 5);
        gridPane.add(senderTextField, 1, 5);

        // Create a button to submit the form
        Button submitButton = new Button(SUBMIT);
        submitButton.setOnAction(event2 -> {
            double incomeAmount = 0.0;
            LocalDate incomeDate = datePicker.getValue();
            String incomeDescription = descriptionTextField.getText();
            if (!amountDoubleField.getText().isEmpty()) {
                incomeAmount = Double.parseDouble(amountDoubleField.getText());
            }
            String incomeCategory = comboBox.getValue();
            String incomeSender = senderTextField.getText();

            if (incomeDate == null || incomeDescription.isEmpty() || incomeAmount == 0.0 || incomeCategory.isEmpty()
                    || incomeSender.isEmpty()) {
                errorMessage.setText(ALL_FILLED);
            } else {
                if (incomeAmount < 0) {
                    incomeAmount = -incomeAmount;
                }
                Transaction transaction1 =
                        new Transaction(incomeDate, incomeDescription, incomeAmount, incomeCategory, incomeSender, true);
                Database database = new Database(COMMERCE_TRANSACTIONS);
                database.writeObjectToFile(transaction1);
                observableList.add(transaction1);
                populateBudget();
                populateEditBudgetGraph();
                ((Stage) submitButton.getScene().getWindow()).close(); // Close the window
            }
        });

        // Add the button to the GridPane
        gridPane.add(submitButton, 1, 6);

        // Create a new Scene with the GridPane as the root node
        Scene scene = new Scene(gridPane);

        // Create a new Stage to hold the Scene
        Stage popupStage = new Stage();
        popupStage.setScene(scene);

        // Set the title of the Stage and show it
        popupStage.setTitle("Add Income");
        popupStage.setResizable(false);
        popupStage.show();
    }


    /**
     * Allows the user to add an expense to their transactions.
     * Adds it to the observable list and the database.
     *
     * @throws IOException Excpetion
     */
    public void addExpense() throws IOException {
        // Create a GridPane to hold the controls
        GridPane gridPane = new GridPane();
        gridPane.setPrefSize(350, 300);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(10));

        //Add an error message
        Label errorMessage = new Label();
        errorMessage.setText("");
        errorMessage.setTextFill(Color.color(1, 0, 0));
        gridPane.add(errorMessage, 1, 0);

        // Add a DatePicker
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText(DATE_PROMPT_TEXT);
        datePicker.setEditable(false);
        gridPane.add(new Label(DATE_PROMPT_LABEL), 0, 1);
        gridPane.add(datePicker, 1, 1);

        // Add a TextField for description
        TextField descriptionTextField = new TextField();
        descriptionTextField.setPromptText(DESCRIPTION_PROMPT_TEXT);
        gridPane.add(new Label(DESCRIPTION_PROMPT_LABEL), 0, 2);
        gridPane.add(descriptionTextField, 1, 2);

        // Add a DoubleField for amount.
        DoubleField amountDoubleField = new DoubleField();
        gridPane.add(new Label("Amount:"), 0, 3);
        gridPane.add(amountDoubleField, 1, 3);

        // Add a ChoiceBox for category
        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.getItems().addAll("Rent", "Utilities", "Payments", "Insurance"
                , "Employee", "Inventory", "Subscriptions", "Luxuries", "Savings", "Other");
        comboBox.setPromptText("Select Category");
        gridPane.add(new Label("Category:"), 0, 4);
        gridPane.add(comboBox, 1, 4);

        // Add a TextField for sender
        TextField senderTextField = new TextField();
        senderTextField.setPromptText("Sender");
        gridPane.add(new Label("Sender:"), 0, 5);
        gridPane.add(senderTextField, 1, 5);

        // Create a button to submit the form
        Button submitButton = new Button(SUBMIT);
        submitButton.setOnAction(event2 -> {
            double expenseAmount = 0.0;
            LocalDate expenseDate = datePicker.getValue();
            String expenseDescription = descriptionTextField.getText();
            if (!amountDoubleField.getText().isEmpty()) {
                expenseAmount = Double.parseDouble(amountDoubleField.getText());
            }
            String expenseCategory = comboBox.getValue();
            String expenseSender = senderTextField.getText();

            if (expenseDate == null || expenseDescription.isEmpty() || expenseAmount == 0.0 || expenseCategory.isEmpty()
                    || expenseSender.isEmpty()) {
                errorMessage.setText(ALL_FILLED);
            } else {
                if (expenseAmount < 0) {
                    expenseAmount = -expenseAmount;
                }
                Transaction transaction1 =
                        new Transaction(expenseDate, expenseDescription, expenseAmount, expenseCategory, expenseSender, false);
                Database database = new Database(COMMERCE_TRANSACTIONS);
                database.writeObjectToFile(transaction1);
                observableList.add(transaction1);
                populateBudget();
                populateEditBudgetGraph();
                ((Stage) submitButton.getScene().getWindow()).close(); // Close the window
            }
        });

        // Add the button to the GridPane
        gridPane.add(submitButton, 1, 6);

        // Create a new Scene with the GridPane as the root node
        Scene scene = new Scene(gridPane);

        // Create a new Stage to hold the Scene
        Stage popupStage = new Stage();
        popupStage.setScene(scene);

        // Set the title of the Stage and show it
        popupStage.setTitle("Add expense");
        popupStage.setResizable(false);
        popupStage.show();
    }

    @FXML
    private Button darkModeButton;

    @FXML
    void toggleDarkMode() {
        Scene scene = darkModeButton.getScene();
        String financeDarkPath = "/no/stud/ntnu/gruppe5/Themes/financeDark.css";
        if (scene.getStylesheets().contains(financeDarkPath)) {
            scene.getStylesheets().remove(financeDarkPath);
        } else {
            scene.getStylesheets().add(financeDarkPath);
        }
    }


    @FXML
    private TableView<Transaction> transaction;
    @FXML
    private TableColumn<Transaction, LocalDate> date;
    @FXML
    private TableColumn<Transaction, String> description;
    @FXML
    private TableColumn<Transaction, Double> amount;
    @FXML
    private TableColumn<Transaction, String> category;
    @FXML
    private TableColumn<Transaction, String> sender;
    @FXML
    private Label account;
    @FXML
    private DoubleField rent;
    @FXML
    private DoubleField utilities;
    @FXML
    private DoubleField payments;
    @FXML
    private DoubleField insurance;
    @FXML
    private DoubleField employee;
    @FXML
    private DoubleField inventory;
    @FXML
    private DoubleField subscriptions;
    @FXML
    private DoubleField luxury;
    @FXML
    private DoubleField savings;
    @FXML
    private DoubleField other;
    @FXML
    private TextField lastRent;
    @FXML
    private TextField lastUtilities;
    @FXML
    private TextField lastPayments;
    @FXML
    private TextField lastInsurance;
    @FXML
    private TextField lastEmployee;
    @FXML
    private TextField lastInventory;
    @FXML
    private TextField lastSubscriptions;
    @FXML
    private TextField lastLuxury;
    @FXML
    private TextField lastSavings;
    @FXML
    private TextField lastOther;
    @FXML
    private TextField grossProfit;
    @FXML
    private TextField goods;
    @FXML
    private TextField revenue;
    @FXML
    private Label savingsMonth;
    @FXML
    private Label savingsYear;

    @FXML
    private Label dateValue1;
    @FXML
    private DoubleField lastValue1;
    @FXML
    private Label dateValue2;
    @FXML
    private DoubleField lastValue2;
    @FXML
    private Label dateValue3;
    @FXML
    private DoubleField lastValue3;
    @FXML
    private Label dateValue4;
    @FXML
    private DoubleField lastValue4;
    @FXML
    private Label dateValue5;
    @FXML
    private DoubleField lastValue5;
    @FXML
    private Label dateValue6;
    @FXML
    private DoubleField lastValue6;
    @FXML
    private Label dateValue7;
    @FXML
    private DoubleField lastValue7;
    @FXML
    private Label dateValue8;
    @FXML
    private DoubleField lastValue8;
    @FXML
    private Label dateValue9;
    @FXML
    private DoubleField lastValue9;
    @FXML
    private Label dateValue10;
    @FXML
    private DoubleField lastValue10;

    public void newFinancialHealth(){

        // Create a GridPane to hold the controls
        GridPane gridPane;
        gridPane = new GridPane();
        gridPane.setPrefSize(350, 300);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(10));

        //Add an error message
        Label errorMessage = new Label();
        errorMessage.setText("");
        errorMessage.setTextFill(Color.color(1, 0, 0));
        gridPane.add(errorMessage, 1, 0);

        // Add a DoubleField for amount.
        DoubleField valueDoubleField = new DoubleField();
        gridPane.add(new Label("Value:"), 0, 3);
        gridPane.add(valueDoubleField, 1, 3);

        // Create a button to submit the form
        Button submitButton = new Button(SUBMIT);
        submitButton.setOnAction(event2 -> {
            double value = 0.0;
            if (!valueDoubleField.getText().isEmpty()) {
                value = Double.parseDouble(valueDoubleField.getText());
            }

            if (value == 0.0) {
                errorMessage.setText(ALL_FILLED);
            } else {
                if (value < 0) {
                    value = -value;
                }
                FinancialHealth financialHealth =
                        new FinancialHealth(LocalDateTime.now(), value);
                Database database = new Database("financialHealth");
                database.writeFinancialHealthToFile(financialHealth);
                updateFinancialHealth();
                ((Stage) submitButton.getScene().getWindow()).close(); // Close the window
            }
        });

        // Add the button to the GridPane
        gridPane.add(submitButton, 1, 6);

        // Create a new Scene with the GridPane as the root node
        Scene scene = new Scene(gridPane);

        // Create a new Stage to hold the Scene
        Stage popupStage = new Stage();
        popupStage.setScene(scene);

        // Set the title of the Stage and show it
        popupStage.setTitle("Add expense");
        popupStage.setResizable(false);
        popupStage.show();
    }

    public void updateFinancialHealth(){
        Database databaseFinancialHealth = new Database("financialHealth");
        int size = databaseFinancialHealth.readFinancialHealthFromFile().size();
        dateValue1.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-1).getDate());
        lastValue1.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-1).getValue()));
        dateValue2.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-2).getDate());
        lastValue2.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-2).getValue()));
        dateValue3.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-3).getDate());
        lastValue3.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-3).getValue()));
        dateValue4.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-4).getDate());
        lastValue4.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-4).getValue()));
        dateValue5.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-5).getDate());
        lastValue5.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-5).getValue()));
        dateValue6.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-6).getDate());
        lastValue6.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-6).getValue()));
        dateValue7.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-7).getDate());
        lastValue7.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-7).getValue()));
        dateValue8.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-8).getDate());
        lastValue8.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-8).getValue()));
        dateValue9.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-9).getDate());
        lastValue9.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-9).getValue()));
        dateValue10.setText(databaseFinancialHealth.readFinancialHealthFromFile().get(size-10).getDate());
        lastValue10.setText(Double.toString(databaseFinancialHealth.readFinancialHealthFromFile().get(size-10).getValue()));
    }

    @FXML
    private ImageView cloud1;
    @FXML
    private ImageView cloud2;
    @FXML
    private ImageView cloud3;
    @FXML
    private ImageView gov1;
    @FXML
    private ImageView gov2;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        date.setCellValueFactory(new PropertyValueFactory<>(DATE_PROMPT_TEXT));
        description.setCellValueFactory(new PropertyValueFactory<>(DESCRIPTION_PROMPT_TEXT));
        amount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        category.setCellValueFactory(new PropertyValueFactory<>("category"));
        sender.setCellValueFactory(new PropertyValueFactory<>("sender"));
        dateFocus = ZonedDateTime.now();
        today = ZonedDateTime.now();
        drawCalendar();
        try {
            setCurrency();
        } catch (IOException e) {
            logger.log(Level.SEVERE, ERROR_MESSAGE, e);
            e.printStackTrace();
        }
        populateEditBudgetGraph();
        populateActivityNotification();
        CategoryAxis xAxis = (CategoryAxis) editBudgetGraph.getXAxis();
        xAxis.setTickLabelsVisible(false);

        updateFinancialHealth();
        populateBudget();

        TranslateTransition translate1 = new TranslateTransition();
        TranslateTransition translate2 = new TranslateTransition();
        TranslateTransition translate3 = new TranslateTransition();
        ScaleTransition scale4 = new ScaleTransition();
        RotateTransition rotation4 = new RotateTransition();
        ScaleTransition scale3 = new ScaleTransition();
        RotateTransition rotation3 = new RotateTransition();
        translate1.setNode(cloud1);
        translate1.setDuration(Duration.millis(6000));
        translate1.setCycleCount(Animation.INDEFINITE);
        translate1.setByX(-65);
        translate1.setAutoReverse(true);
        translate1.play();
        translate2.setNode(cloud2);
        translate2.setDuration(Duration.millis(7000));
        translate2.setCycleCount(Animation.INDEFINITE);
        translate2.setByX(30);
        translate2.setAutoReverse(true);
        translate2.play();
        translate3.setNode(cloud3);
        translate3.setDuration(Duration.millis(5000));
        translate3.setCycleCount(Animation.INDEFINITE);
        translate3.setByX(-45);
        translate3.setAutoReverse(true);
        translate3.play();
        scale3.setNode(gov1);
        scale3.setDuration(Duration.millis(5000));
        scale3.setCycleCount(Animation.INDEFINITE);
        scale3.setByX(0.2);
        scale3.setByY(0.2);
        scale3.setAutoReverse(true);
        scale3.play();
        rotation3.setNode(gov1);
        rotation3.setDuration(Duration.millis(7000));
        rotation3.setCycleCount(Animation.INDEFINITE);
        rotation3.setFromAngle(-10);
        rotation3.setToAngle(10);
        rotation3.setAutoReverse(true);
        rotation3.play();
        scale4.setNode(gov2);
        scale4.setDuration(Duration.millis(5000));
        scale4.setCycleCount(Animation.INDEFINITE);
        scale4.setByX(0.2);
        scale4.setByY(0.2);
        scale4.setAutoReverse(true);
        scale4.play();
        rotation4.setNode(gov2);
        rotation4.setDuration(Duration.millis(7000));
        rotation4.setCycleCount(Animation.INDEFINITE);
        rotation4.setFromAngle(-10);
        rotation4.setToAngle(10);
        rotation4.setAutoReverse(true);
        rotation4.play();

    }

    /**
     * FILLS THE EXISTING BUDGET BASED ON PREVIOUS ENTRY
     */
    public void populateBudget(){

        Database database = new Database(COMMERCE_TRANSACTIONS);
        account.setText(String.valueOf(database.getSumOfBalance(database.convertFiletoArrayListOfTransactions())));

        this.observableList = FXCollections.observableArrayList();
        observableList.addAll(
                database.convertFiletoArrayListOfTransactions().getTransactionArrayList());
        transaction.setItems(observableList);
        transaction.getSortOrder().add(date);
        Database budgetDatabase = new Database("commerceBudget");
        List<String> budgetList = budgetDatabase.writeBudgetDatabaseToArrayListString();
        List<DoubleField> fieldList =
                Arrays.asList(rent, utilities, payments, insurance, employee, inventory, subscriptions,
                        luxury, savings, other);
        int index = 0;
        for (DoubleField d : fieldList) {
            d.setText(budgetList.get(index));
            index++;
        }
        List<TextField> textFieldList = Arrays.asList(lastRent, lastUtilities, lastPayments, lastInsurance
                , lastEmployee, lastInventory, lastSubscriptions
                , lastLuxury, lastSavings, lastOther);

        index = 0;
        for (TextField t : textFieldList) {
            t.setText(String.valueOf(database.convertFiletoArrayListOfTransactions().getExpensesByCategory().get(index)));
            t.setDisable(true);
            index++;
        }
        List<TextField> incomeList = Arrays.asList(grossProfit, goods, revenue);
        index = 0;
        for (TextField f : incomeList) {
            f.setText(String.valueOf(database.convertFiletoArrayListOfTransactions().getIncomesByCategory().get(index)));
            index++;
        }

        double monthlyAmount = 0.0;
        List<Transaction> monthlyAmountList = database.convertFiletoArrayListOfTransactions().getLastMonthExpensesAndIncome();
        for (Transaction t : monthlyAmountList) {
            monthlyAmount += t.getAmount();
        }

        savingsMonth.setText(String.valueOf(monthlyAmount));
        if (savingsMonth.getText().contains("-")){
            savingsMonth.setStyle("-fx-text-fill: #ff0000; -fx-background-radius: 40; -fx-padding: 20");
        }

        double yearlyAmount = 0.0;
        TransactionList yearlyAmountList = database.convertFiletoArrayListOfTransactions();
        for (int i = 0; i < 12; i++) {
            int currentYear = Year.now().getValue();
            List<Transaction> monthlyList = yearlyAmountList.getTransactionsByMonth(i, currentYear);
            for (Transaction t : monthlyList) {
                yearlyAmount += t.getAmount();
            }
        }

        savingsYear.setText(String.valueOf(yearlyAmount));
        if (savingsYear.getText().contains("-")){
            savingsYear.setStyle("-fx-text-fill: #ff0000; -fx-background-radius: 40; -fx-padding: 20");
        }

        ContextMenu contextMenu = new ContextMenu();
        MenuItem editMenuItem = new MenuItem("Edit");
        MenuItem deleteMenuItem = new MenuItem("Delete");
        deleteMenuItem.setOnAction(event -> {
            Database database1 = new Database(COMMERCE_TRANSACTIONS);
            // Get the selected item and remove it from the observable list
            Transaction selectedItem = transaction.getSelectionModel().getSelectedItem();
            observableList.remove(selectedItem);

            // Delete the item from the database
            database1.deleteTransaction(selectedItem);
        });
        editMenuItem.setOnAction(event -> {
            Database database1 = new Database(COMMERCE_TRANSACTIONS);
            // Get the selected item and remove it from the observable list
            Transaction selectedItem = transaction.getSelectionModel().getSelectedItem();
            if(selectedItem != null){
                observableList.remove(selectedItem);
                // Delete the item from the database
                database1.deleteTransaction(selectedItem);
                if(selectedItem.getIsIncome()){
                    try {
                        addIncome();
                    } catch (IOException e) {
                        logger.log(Level.SEVERE, ERROR_MESSAGE, e);
                        e.printStackTrace();
                    }
                }else{
                    try {
                        addExpense();
                    } catch (IOException e) {
                        logger.log(Level.SEVERE, ERROR_MESSAGE, e);
                        e.printStackTrace();
                    }
                }
            }
        });
        contextMenu.getItems().addAll(editMenuItem, deleteMenuItem);

        // Set the context menu on the table view
        transaction.setContextMenu(contextMenu);
    }

    @FXML
    private DoubleField grossIncome;
    @FXML
    private DoubleField percentage;
    @FXML
    private DoubleField currentTax;
    @FXML
    private Label netIncome;


    public void refresh(){
        double gross;
        if(grossIncome.getText().isEmpty() || grossIncome.getText().isBlank()){
            gross = 0;
        }else{
            gross = Double.parseDouble(this.grossIncome.getText());
        }
        double percent;
        if(percentage.getText().isBlank() || percentage.getText().isEmpty()) {
            percent = 0;
        }else if(((Double.parseDouble(this.percentage.getText()) <= 100) &&
                (Double.parseDouble(this.percentage.getText()) >= 0))) {
            percent = Double.parseDouble(this.percentage.getText());
        } else{
            percent = 0;
        }
        currentTax.setText(Double.toString(gross/100*percent));
        netIncome.setText(Double.toString(gross-currentTax.getDouble()));

        ContextMenu contextMenu = new ContextMenu();
        MenuItem copyMenuItem = new MenuItem("Copy");
        copyMenuItem.setOnAction(event -> {
            String netIncomeText = netIncome.getText();
            Clipboard clipboard = Clipboard.getSystemClipboard();
            ClipboardContent content = new ClipboardContent();
            content.putString(netIncomeText);
            clipboard.setContent(content);
        });
        contextMenu.getItems().add(copyMenuItem);
        // set the context menu to the TextField or any other node you want to attach it to
        netIncome.setContextMenu(contextMenu);
    }



    public void populateEditBudgetGraph() {
        Database database = new Database(COMMERCE_TRANSACTIONS);
        TransactionList transactionList = database.convertFiletoArrayListOfTransactions();
        // Get the current date and calculate the last 3 months
        LocalDate currentDate = LocalDate.now();
        LocalDate[] lastThreeMonths = new LocalDate[3];
        for (int i = 0; i < 3; i++) {
            lastThreeMonths[i] = currentDate.minusMonths(i);
        }

        editBudgetGraph.getData().clear();
        String expensesCategory = "Expenses";
        String incomeCategory = "Income";

        // Iterate through the last 3 months and accumulate the transactions
        for (LocalDate currentMonth : lastThreeMonths) {
            List<Transaction> tl = transactionList.getTransactionsByMonth(currentMonth.getMonthValue(), currentMonth.getYear());
            TransactionList filteredTransactions = new TransactionList();
            for (Transaction t : tl) {
                filteredTransactions.addTransactions(t);
            }

            List<Transaction> monthlyIncome = filteredTransactions.getTransactionsIncome();
            List<Transaction> monthlyExpenses = filteredTransactions.getTransactionsExpenses();


            double totalIncome = monthlyIncome.stream().mapToDouble(Transaction::getAmount).sum();
            double totalExpenses = monthlyExpenses.stream().mapToDouble(Transaction::getAmount).sum();

            XYChart.Series<String, Double> expensesSeries = new XYChart.Series<>();
            expensesSeries.setName(expensesCategory + " " + currentMonth.getMonth());
            expensesSeries.getData().add(new XYChart.Data<>(expensesCategory + " " + currentMonth.getMonth(), totalExpenses * -1));


            XYChart.Series<String, Double> incomeSeries = new XYChart.Series<>();
            incomeSeries.setName(incomeCategory + " " + currentMonth.getMonth());
            incomeSeries.getData().add(new XYChart.Data<>(incomeCategory + " " + currentMonth.getMonth(), totalIncome));

            editBudgetGraph.getData().addAll(expensesSeries, incomeSeries);

        }
    }



    /**
     * Allows the user to search after transactions based on the description.
     */
    public void searchTransactions(){
        FilteredList<Transaction> filteredList = new FilteredList<>(observableList);
        Predicate<Transaction> containsSearch =
                searchTransaction -> searchTransaction.getDescription().toLowerCase()
                        .contains(searchParameter.getText().toLowerCase());
        filteredList.setPredicate(containsSearch);
        transaction.setItems(filteredList);
    }


    private void drawCalendar() {
        year.setText(String.valueOf(dateFocus.getYear()));
        month.setText(String.valueOf(dateFocus.getMonth()));

        double calendarWidth = calendar.getPrefWidth();
        double calendarHeight = calendar.getPrefHeight();
        double strokeWidth = 1;
        double spacingH = calendar.getHgap();
        double spacingV = calendar.getVgap();


        //List of activities for a given month
        Map<Integer, List<CalendarActivity>> calendarActivityMap =
                getCalendarActivitiesMonth();

        int monthMaxDate = dateFocus.getMonth().maxLength();
        //Check for leap year
        if (dateFocus.getYear() % 4 != 0 && monthMaxDate == 29) {
            monthMaxDate = 28;
        }
        int dateOffset = ZonedDateTime.of(dateFocus.getYear(), dateFocus.getMonthValue(), 1, 0, 0, 0, 0,
                dateFocus.getZone()).getDayOfWeek().getValue();

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                Rectangle rectangle = new Rectangle();
                rectangle.setId("calendarRectangle");
                double cornerRadius = 10;
                rectangle.setArcWidth(cornerRadius);
                rectangle.setArcHeight(cornerRadius);
                rectangle.setStrokeWidth(strokeWidth);
                double rectangleWidth = (calendarWidth / 7) - strokeWidth - spacingH;
                rectangle.setWidth(rectangleWidth);
                double rectangleHeight = (calendarHeight / 6) - strokeWidth - spacingV;
                rectangle.setHeight(rectangleHeight);
                StackPane stackPane = new StackPane();
                stackPane.getChildren().add(rectangle);

                int calculatedDate = (j + 1) + (7 * i);
                if (calculatedDate > dateOffset) {
                    int currentDate = calculatedDate - dateOffset;
                    if (currentDate <= monthMaxDate) {
                        Text dateText = new Text(String.valueOf(currentDate));
                        dateText.setFont(Font.font("Arial", FontWeight.BOLD, 12));
                        dateText.setId("calendarText");
                        stackPane.getChildren().add(dateText);

                        HBox dateBox = new HBox();
                        dateBox.setAlignment(Pos.BOTTOM_RIGHT);
                        dateBox.setPadding(new Insets(10));

                        dateBox.getChildren().add(dateText);
                        stackPane.getChildren().add(dateBox);

                        List<CalendarActivity> calendarActivities = calendarActivityMap.get(currentDate);
                        if (calendarActivities != null) {
                            createCalendarActivity(calendarActivities, rectangleHeight, rectangleWidth,
                                    stackPane);
                        }
                    }
                    if (today.getYear() == dateFocus.getYear() && today.getMonth() == dateFocus.getMonth()
                            && today.getDayOfMonth() == currentDate) {
                        rectangle.setId("todayRectangle");
                    }
                }
                calendar.getChildren().add(stackPane);
            }
        }
    }


    @FXML
    private TableView<CalendarActivity> upcomingActivityBox;
    @FXML
    private Label todaysDate;

    private static final String UPCOMING_COMMERCE_ACTIVITIES = "upcomingCommerceActivities";

    public void populateActivityNotification() {
        Database database = new Database(UPCOMING_COMMERCE_ACTIVITIES);
        List<CalendarActivity> calendarActivityArrayList = database.convertFiletoArrayListOfActivities();
        LocalDate currentDate = LocalDate.now();

        ArrayList<CalendarActivity> upcomingActivities = new ArrayList<>();
        for (CalendarActivity activity : calendarActivityArrayList) {
            if (!activity.getDate().isBefore(currentDate)) {
                upcomingActivities.add(activity);
            }
        }

        TableColumn<CalendarActivity, LocalDate> dateCol = new TableColumn<>("Coming up:");
        dateCol.setCellValueFactory(new PropertyValueFactory<>(DATE_PROMPT_TEXT));
        dateCol.setId("dateCol");

        // create a column for the activity date
        TableColumn<CalendarActivity, String> titleCol = new TableColumn<>("");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("activityTitle"));
        titleCol.setId("titleCol");

        TableColumn<CalendarActivity, String> textCol = new TableColumn<>("");
        textCol.setCellValueFactory(new PropertyValueFactory<>("activity"));
        textCol.setId("textCol");

        // add the columns to the table view
        upcomingActivityBox.getColumns().addAll(dateCol, titleCol, textCol);
        upcomingActivityBox.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-font-size: 19px; -fx-font-weight: bold");

        // add the data to the table view
        upcomingActivityBox.setItems(FXCollections.observableArrayList(upcomingActivities));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd. MMMM yyyy");
        String formattedDate = formatter.format(today);
        todaysDate.setText(formattedDate);

        ContextMenu contextMenu = new ContextMenu();
        MenuItem deleteMenuItem = new MenuItem("Delete");
        deleteMenuItem.setOnAction(event -> {
            Database database1 = new Database(UPCOMING_COMMERCE_ACTIVITIES);
            // Get the selected item and remove it from the observable list
            CalendarActivity selectedItem = upcomingActivityBox.getSelectionModel().getSelectedItem();
            upcomingActivities.remove(selectedItem);

            // Delete the item from the database
            database1.deleteActivity(selectedItem);
            upcomingActivityBox.setItems(FXCollections.observableArrayList(upcomingActivities));
            calendar.getChildren().clear();
            drawCalendar();
        });
        contextMenu.getItems().add(deleteMenuItem);

        // Set the context menu on the table view
        upcomingActivityBox.setContextMenu(contextMenu);
    }




    private void createCalendarActivity(List<CalendarActivity> calendarActivities,
                                        double rectangleHeight, double rectangleWidth,
                                        StackPane stackPane) {
        VBox calendarActivityBox = new VBox();
        for (int k = 0; k < calendarActivities.size(); k++) {
            if (k >= 2) {
                Text moreActivities = new Text("...");
                moreActivities.setId("moreActivities");
                calendarActivityBox.getChildren().add(moreActivities);
                moreActivities.setOnMouseClicked(mouseEvent -> {
                });
                break;
            }
            Text title = new Text(calendarActivities.get(k).getActivityTitle());
            Text text = new Text(calendarActivities.get(k).getActivity());
            calendarActivityBox.getChildren().add(title);

            title.setOnMouseEntered(mouseEvent -> title.setFill(Color.DARKCYAN));
            title.setOnMouseExited(mouseEvent -> title.setFill(Color.BLACK));

            title.setOnMouseClicked(mouseEvent -> {
                //On Text clicked
                Alert alertDialog = new Alert(Alert.AlertType.INFORMATION);
                alertDialog.setGraphic(null);

                alertDialog.setTitle("This day");
                alertDialog.setHeaderText(title.getText());
                alertDialog.setContentText(text.getText());
                alertDialog.showAndWait();
            });
        }
        calendarActivityBox.setTranslateY((rectangleHeight / 2) * 0.20);
        calendarActivityBox.setMaxWidth(rectangleWidth / 2);
        calendarActivityBox.setMaxHeight(rectangleHeight / 2);
        stackPane.getChildren().add(calendarActivityBox);
    }

    private Map<Integer, List<CalendarActivity>> createCalendarMap(
            List<CalendarActivity> calendarActivities) {
        Map<Integer, List<CalendarActivity>> calendarActivityMap = new HashMap<>();

        for (CalendarActivity activity : calendarActivities) {
            int activityMonth = activity.getDate().getMonthValue();
            Date currentDate = new Date();
            LocalDate localDate = currentDate. toInstant(). atZone(ZoneId. systemDefault()). toLocalDate();
            int currentMonth = localDate. getMonthValue();
            if (activityMonth == currentMonth){
                int activityDate = activity.getDate().getDayOfMonth();
                if (!calendarActivityMap.containsKey(activityDate)) {
                    calendarActivityMap.put(activityDate, List.of(activity));
                } else {
                    List<CalendarActivity> oldListByDate = calendarActivityMap.get(activityDate);

                    List<CalendarActivity> newList = new ArrayList<>(oldListByDate);
                    newList.add(activity);
                    calendarActivityMap.put(activityDate, newList);
                }
            }

        }
        return calendarActivityMap;
    }

    private Map<Integer, List<CalendarActivity>> getCalendarActivitiesMonth() {

        List<CalendarActivity> calendarActivities;

        Database activities = new Database(UPCOMING_COMMERCE_ACTIVITIES);

        calendarActivities = activities.convertFiletoArrayListOfActivities();

        return createCalendarMap(calendarActivities);

    }



    public void setBudget() {
        Database budgetDatabase = new Database("commerceBudget");
        List<DoubleField> fieldList = Arrays.asList(rent, utilities, payments, insurance, employee, inventory, subscriptions, luxury, savings, other);
        ArrayList<String> stringArrayList = new ArrayList<>();

        for (DoubleField d : fieldList) {
            stringArrayList.add(d.getText() + ",");
        }
        budgetDatabase.writeBudgetToDatabase(stringArrayList);
    }

    public void addActivity() {
        // Create a GridPane to hold the controls
        GridPane gridPane = new GridPane();
        gridPane.setPrefSize(350, 300);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(10));

        //Add an error message
        Label errorMessage = new Label();
        errorMessage.setText("");
        errorMessage.setTextFill(Color.color(1, 0, 0));
        gridPane.add(errorMessage, 1, 0);

        // Add a DatePicker
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText(DATE_PROMPT_TEXT);
        datePicker.setEditable(false);
        gridPane.add(new Label(DATE_PROMPT_LABEL), 0, 1);
        gridPane.add(datePicker, 1, 1);

        TextField titleTextField = new TextField();
        titleTextField.setPromptText(DESCRIPTION_PROMPT_TEXT);
        gridPane.add(new Label(DESCRIPTION_PROMPT_LABEL), 0, 2);
        gridPane.add(titleTextField, 1, 2);

        // Add a TextField for description
        TextField textTextfield = new TextField();
        textTextfield.setPromptText(DESCRIPTION_PROMPT_TEXT);
        gridPane.add(new Label(DESCRIPTION_PROMPT_LABEL), 0, 3);
        gridPane.add(textTextfield, 1, 3);

        // Create a button to submit the form
        Button submitButton = new Button(SUBMIT);
        submitButton.setOnAction(event1 -> {
            LocalDate activityDate = datePicker.getValue();
            String activityTitle = titleTextField.getText();
            String activityText = textTextfield.getText();

            if (activityDate == null || activityTitle.isEmpty() || activityText.isEmpty()) {
                errorMessage.setText(ALL_FILLED);
            } else {
                CalendarActivity calendarActivity1 = new CalendarActivity(activityDate, activityTitle, activityText);
                Database database = new Database(UPCOMING_COMMERCE_ACTIVITIES);
                database.writeActivityToFile(calendarActivity1);
                ((Stage) submitButton.getScene().getWindow()).close(); // Close the window
                calendar.getChildren().clear();
                drawCalendar();
                populateActivityNotification();
            }
        });


        // Add the button to the GridPane
        gridPane.add(submitButton, 1, 6);

        // Create a new Scene with the GridPane as the root node
        Scene scene = new Scene(gridPane);

        // Create a new Stage to hold the Scene
        Stage popupStage = new Stage();
        popupStage.setScene(scene);

        // Set the title of the Stage and show it
        popupStage.setTitle("Add activity");
        popupStage.setResizable(false);
        popupStage.show();
    }



}