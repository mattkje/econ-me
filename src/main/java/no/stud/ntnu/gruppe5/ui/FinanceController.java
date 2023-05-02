package no.stud.ntnu.gruppe5.ui;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Year;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.animation.Animation;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import no.stud.ntnu.gruppe5.logic.CalendarActivity;
import no.stud.ntnu.gruppe5.logic.Database;
import no.stud.ntnu.gruppe5.logic.DoubleField;
import no.stud.ntnu.gruppe5.logic.Transaction;
import no.stud.ntnu.gruppe5.logic.TransactionList;
import javafx.scene.chart.StackedBarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.CategoryAxis;


/**
 * Controller class for all  finance&me related tabs. Each section is under the same java file
 * This includes: Overview, Transactions and Budget
 */
public class FinanceController implements Initializable {
    // ObservableList to populate table in transaction tab
    private ObservableList<Transaction> observableList;

    private static final Logger logger = Logger.getLogger(FinanceController.class.getName());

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
     * @throws IOException Expection
     */
    public void logOut() throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.reset();
        m.start(new Stage());
    }

    /**
     * Opens the settings stage.
     * @throws IOException Expection
     */
    public void settings() throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.openSettings(new Stage());
    }

    /**
     * Returns to the main menu stage.
     * @throws IOException Expection
     */
    public void mainMenu() throws IOException {
        EconMeApplication m = new EconMeApplication();
        m.reset();
        m.start(new Stage());
        m.selectEdition(new Stage());
    }

    //Variable for every currency label in application.
    @FXML private Label currency1;
    @FXML private Label currency2;
    @FXML private Label currency3;
    @FXML private Label currency4;
    @FXML private Label currency5;
    @FXML private Label currency6;
    @FXML private Label currency7;
    @FXML private Label currency8;
    @FXML private Label currency9;
    @FXML private Label currency10;
    @FXML private Label currency11;
    @FXML private Label currency12;
    @FXML private Label currency13;
    @FXML private Label currency14;
    @FXML private Label currency15;
    @FXML private Label currency16;
    @FXML private Label currency17;
    @FXML private Label currency18;
    @FXML private Label currency19;
    @FXML private Label currency20;
    @FXML private Label currency21;
    @FXML private Label currency22;
    @FXML private Label currency23;
    @FXML private Label currency24;
    @FXML private Label currency25;
    @FXML private Label currency26;

    /**
     * Sets the global currency in the application to whatever the user desires.
     *
     * @throws IOException Expection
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
    }


    /**
     *
     */
    private static final String DATE_PROMPT_LABEL = "Date:";
    private static final String DATE_PROMPT_TEXT = "Date";
    private static final String DESCRIPTION_PROMPT_LABEL = "Description:";

    private static final String DESCRIPTION_PROMPT_TEXT = "Description";
    private static final String SUBMIT = "Submit";

    private static final String ALL_FILLED = "All fields must be filled";

    private static final String PERSONAL_TRANSACTIONS = "personalTransactions";

    /**
     * Allows the user to add income to the transactionList.
     * This represents both the popupwindow and the action that adds it to the txt database and list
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
        comboBox.getItems().addAll("Work", "Investments", "Gifts");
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
                Database database = new Database(PERSONAL_TRANSACTIONS);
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
        comboBox.getItems().addAll("Rent", "Utilities", "Food", "Insurance"
                , "Kindergarten", "Personal care", "Subscriptions", "Luxuries", "Savings", "Other");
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
                Database database = new Database(PERSONAL_TRANSACTIONS);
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

    /**
     * Toggles dark mode by changing stylesheets.
     */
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
    private DoubleField food;
    @FXML
    private DoubleField insurance;
    @FXML
    private DoubleField kindergarten;
    @FXML
    private DoubleField personal;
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
    private TextField lastFood;
    @FXML
    private TextField lastInsurance;
    @FXML
    private TextField lastKindergarten;
    @FXML
    private TextField lastPersonal;
    @FXML
    private TextField lastSubscriptions;
    @FXML
    private TextField lastLuxury;
    @FXML
    private TextField lastSavings;
    @FXML
    private TextField lastOther;
    @FXML
    private TextField work;
    @FXML
    private TextField investments;
    @FXML
    private TextField gifts;
    @FXML
    private Label savingsMonth;
    @FXML
    private Label savingsYear;
    @FXML
    private ImageView gov1;

    /**
     * Initializes the calendar, budget/budget graphs, activities and animations for finance&Me.
     * @param url The location used to resolve relative paths for the root object.
     * @param resourceBundle the resource bundle used to localize the root object.
     */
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
        populateBudget();

        ScaleTransition scale3 = new ScaleTransition();
        RotateTransition rotation3 = new RotateTransition();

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


    }

    /**
     * Populates the budget from Database.
     */
    public void populateBudget(){
        Database database = new Database(PERSONAL_TRANSACTIONS);
        account.setText(String.valueOf(database.getSumOfBalance(database.convertFiletoArrayListOfTransactions())));

        this.observableList = FXCollections.observableArrayList();
        observableList.addAll(
                database.convertFiletoArrayListOfTransactions().getTransactionArrayList());
        transaction.setItems(observableList);
        transaction.getSortOrder().add(date);

        // FILLS THE EXISTING BUDGET BASED ON PREVIOUS ENTRY

        Database budgetDatabase = new Database("budget");
        List<String> budgetList = budgetDatabase.writeBudgetDatabaseToArrayListString();
        List<DoubleField> fieldList =
                Arrays.asList(rent, utilities, food, insurance, kindergarten, personal, subscriptions,
                        luxury, savings, other);
        int index = 0;
        for (DoubleField d : fieldList) {
            d.setText(budgetList.get(index));
            index++;
        }
        List<TextField> textFieldList = Arrays.asList(lastRent, lastUtilities, lastFood, lastInsurance
                , lastKindergarten, lastPersonal, lastSubscriptions
                , lastLuxury, lastSavings, lastOther);

        index = 0;
        for (TextField t : textFieldList) {
            t.setText(String.valueOf(database.convertFiletoArrayListOfTransactions().getExpensesByCategory().get(index)));
            t.setDisable(true);
            index++;
        }
        List<TextField> incomeList = Arrays.asList(work, investments, gifts);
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
            Database database1 = new Database(PERSONAL_TRANSACTIONS);
            // Get the selected item and remove it from the observable list
            Transaction selectedItem = transaction.getSelectionModel().getSelectedItem();
            observableList.remove(selectedItem);

            // Delete the item from the database
            database1.deleteTransaction(selectedItem);
        });
        editMenuItem.setOnAction(event -> {
            Database database1 = new Database(PERSONAL_TRANSACTIONS);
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


    public void populateEditBudgetGraph() {
        Database database = new Database(PERSONAL_TRANSACTIONS);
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
        for (LocalDate activityMonth : lastThreeMonths) {
            List<Transaction> tl = transactionList.getTransactionsByMonth(activityMonth.getMonthValue(), activityMonth.getYear());
            TransactionList filteredTransactions = new TransactionList();
            for (Transaction t : tl) {
                filteredTransactions.addTransactions(t);
            }

            List<Transaction> monthlyIncome = filteredTransactions.getTransactionsIncome();
            List<Transaction> monthlyExpenses = filteredTransactions.getTransactionsExpenses();


            double totalIncome = monthlyIncome.stream().mapToDouble(Transaction::getAmount).sum();
            double totalExpenses = monthlyExpenses.stream().mapToDouble(Transaction::getAmount).sum();

            XYChart.Series<String, Double> expensesSeries = new XYChart.Series<>();
            expensesSeries.setName(expensesCategory + " " + activityMonth.getMonth());
            expensesSeries.getData().add(new XYChart.Data<>(expensesCategory + " " + activityMonth.getMonth(), totalExpenses * -1));


            XYChart.Series<String, Double> incomeSeries = new XYChart.Series<>();
            incomeSeries.setName(incomeCategory + " " + activityMonth.getMonth());
            incomeSeries.getData().add(new XYChart.Data<>(incomeCategory + " " + activityMonth.getMonth(), totalIncome));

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

    /**
     * Draws the calendar interface with the set dates.
     */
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

    private static final String UPCOMING_ACTIVITIES = "upcomingActivities";

    /**
     * Populates the upcoming activity notification box with upcoming activities.
     * Retrieves the activities from the database then adds them to the table view.
     */
    public void populateActivityNotification() {
        Database database = new Database(UPCOMING_ACTIVITIES);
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
            Database database1 = new Database(UPCOMING_ACTIVITIES);
            // Get the selected item and remove it from the observable list
            CalendarActivity selectedItem = upcomingActivityBox.getSelectionModel().getSelectedItem();
            upcomingActivities.remove(selectedItem);

            // Delete the item from the database
            database1.deleteActivity(selectedItem);
            upcomingActivityBox.setItems(FXCollections.observableArrayList(upcomingActivities));
            calendar.getChildren().clear();
            drawCalendar();
            populateActivityNotification();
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
            Date curentDate = new Date();
            LocalDate localDate = curentDate. toInstant(). atZone(ZoneId. systemDefault()). toLocalDate();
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

        Database activities = new Database(UPCOMING_ACTIVITIES);

        calendarActivities = activities.convertFiletoArrayListOfActivities();

        return createCalendarMap(calendarActivities);

    }


    /**
     * Lets the user set the budget.
     */
    public void setBudget() {
        Database budgetDatabase = new Database("budget");
        List<DoubleField> fieldList = Arrays.asList(rent, utilities, food, insurance, kindergarten, personal, subscriptions, luxury, savings, other);
        ArrayList<String> stringArrayList = new ArrayList<>();

        for (DoubleField d : fieldList) {
            stringArrayList.add(d.getText() + ",");
        }
        budgetDatabase.writeBudgetToDatabase(stringArrayList);
    }

    /**
     * Lets the user add an activity to the calendar.
     */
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
                Database database = new Database(UPCOMING_ACTIVITIES);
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