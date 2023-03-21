package no.stud.ntnu.gruppe5;


import com.sun.javafx.scene.control.DoubleField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class FxmlFinanceController implements Initializable {
    private ObservableList<Transaction> observableList;

    public void logOut(ActionEvent event) throws IOException {
        Main m = new Main();
        m.reset();
        m.start(new Stage());
    }

    public void addIncome(ActionEvent event) throws IOException{
        // Create a GridPane to hold the controls
        GridPane gridPane = new GridPane();
        gridPane.setPrefSize(300, 300);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(10));

        //Add an error message
        Label errorMessage = new Label();
        errorMessage.setText("");
        errorMessage.setTextFill(Color.color(1, 0, 0));
        gridPane.add(errorMessage,1,0);

        // Add a DatePicker
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Date");
        gridPane.add(new Label("Date:"), 0, 1);
        gridPane.add(datePicker, 1, 1);

        // Add a TextField for description
        TextField descriptionTextField = new TextField();
        descriptionTextField.setPromptText("Description");
        gridPane.add(new Label("Description:"), 0, 2);
        gridPane.add(descriptionTextField, 1, 2);


        Pattern validEditingState = Pattern.compile("-?(([1-9][0-9]*)|0)?(\\.[0-9]*)?");
        UnaryOperator<TextFormatter.Change> filter = c -> {
            String text = c.getControlNewText();
            if (validEditingState.matcher(text).matches()) {
                return c ;
            } else {
                return null ;
            }
        };
        StringConverter<Double> converter = new StringConverter<Double>() {
            @Override
            public Double fromString(String s) {
                if (s.isEmpty() || "-".equals(s) || ".".equals(s) || "-.".equals(s)) {
                    return 0.0 ;
                } else {
                    return Double.valueOf(s);
                }
            }
            @Override
            public String toString(Double d) {
                return d.toString();
            }
        };
        TextFormatter<Double> textFormatter = new TextFormatter<>(converter, 0.0, filter);
        TextField amountTextField = new TextField();
        amountTextField.setTextFormatter(textFormatter);
        amountTextField.setPromptText("Amount");
        gridPane.add(new Label("Amount:"), 0, 3);
        gridPane.add(amountTextField, 1, 3);

        // Add a TextField for amount
        /*TextField amountTextField = new TextField();
        amountTextField.setPromptText("Amount");
        gridPane.add(new Label("Amount:"), 0, 3);
        gridPane.add(amountTextField, 1, 3);
         */

        // Add a ChoiceBox for category
        TextField categoryChoiceBox = new TextField();
        categoryChoiceBox.setPromptText("Category");
        gridPane.add(new Label("Category:"), 0, 4);
        gridPane.add(categoryChoiceBox, 1, 4);

        // Add a TextField for sender
        TextField senderTextField = new TextField();
        senderTextField.setPromptText("Sender");
        gridPane.add(new Label("Sender:"), 0, 5);
        gridPane.add(senderTextField, 1, 5);

        // Create a button to submit the form
        Button submitButton = new Button("Submit");
        submitButton.setOnAction(event2 -> {
            Double amount = 0.0;
            LocalDate date = datePicker.getValue();
            System.out.println(date);
            String description = descriptionTextField.getText();
            if (!amountTextField.getText().isEmpty()) {
                 amount = Double.valueOf(amountTextField.getText());
            }
            String category = categoryChoiceBox.getText();
            String sender = senderTextField.getText();

            if( date == null|| description.isEmpty()  || amount == 0.0 || category.isEmpty() || sender.isEmpty() ){
                errorMessage.setText("All fields must be filled");
            } else {
                Transaction transaction1 = new Transaction(date,description,amount,category,sender,true);
                Database database = new Database("personalTransactions");
                database.writeObjectToFile(transaction1);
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
        popupStage.show();
    }

    public void addExpence(ActionEvent event) throws IOException{
        // Create a GridPane to hold the controls
        GridPane gridPane = new GridPane();
        gridPane.setPrefSize(300, 300);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(10));

        // Add a DatePicker
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Date");
        gridPane.add(new Label("Date:"), 0, 1);
        gridPane.add(datePicker, 1, 1);

        // Add a TextField for description
        TextField descriptionTextField = new TextField();
        descriptionTextField.setPromptText("Description");
        gridPane.add(new Label("Description:"), 0, 2);
        gridPane.add(descriptionTextField, 1, 2);

        // Add a TextField for amount
        TextField amountTextField = new TextField();
        amountTextField.setPromptText("Amount");
        gridPane.add(new Label("Amount:"), 0, 3);
        gridPane.add(amountTextField, 1, 3);

        // Add a ChoiceBox for category
        TextField categoryChoiceBox = new TextField();
        categoryChoiceBox.setPromptText("Category");
        gridPane.add(new Label("Category:"), 0, 4);
        gridPane.add(categoryChoiceBox, 1, 4);

        // Add a TextField for sender
        TextField senderTextField = new TextField();
        senderTextField.setPromptText("Sender");
        gridPane.add(new Label("Sender:"), 0, 5);
        gridPane.add(senderTextField, 1, 5);

        // Create a button to submit the form
        Button submitButton = new Button("Submit");
        submitButton.setOnAction(event2 -> {
            LocalDate date = datePicker.getValue();
            String description = descriptionTextField.getText();
            Double amount = Double.valueOf(amountTextField.getText());
            String category = categoryChoiceBox.getText();
            String sender = senderTextField.getText();

            Transaction transaction1 = new Transaction(date,description, amount,category,sender,true);
            Database database = new Database("personalBalance");
            observableList.add(transaction1);
            database.writeObjectToFile(transaction1);




            ((Stage) submitButton.getScene().getWindow()).close(); // Close the window


            ((Stage) submitButton.getScene().getWindow()).close(); // Close the window
        });

        // Add an event handler to the button to print out the form data
        submitButton.setOnAction(event2 -> {
            System.out.println("Date: " + datePicker.getValue());
            System.out.println("Description: " + descriptionTextField.getText());
            System.out.println("Amount: " + amountTextField.getText());
            System.out.println("Category: " + categoryChoiceBox.getText());
            System.out.println("Sender: " + senderTextField.getText());
        });

        // Add the button to the GridPane
        gridPane.add(submitButton, 1, 5);

        // Create a new Scene with the GridPane as the root node
        Scene scene = new Scene(gridPane);

        // Create a new Stage to hold the Scene
        Stage popupStage = new Stage();
        popupStage.setScene(scene);

        // Set the title of the Stage and show it
        popupStage.setTitle("Add Expense");
        popupStage.show();
    }

    @FXML private TableView<Transaction> transaction;
    @FXML private TableColumn<Transaction,LocalDate> date;
    @FXML private TableColumn<Transaction,String> description;
    @FXML private TableColumn<Transaction,Double> amount;
    @FXML private TableColumn<Transaction,String>category;
    @FXML private TableColumn<Transaction,String> sender;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        date.setCellValueFactory(new PropertyValueFactory<Transaction,LocalDate>("date"));
        description.setCellValueFactory(new PropertyValueFactory<Transaction,String>("description"));
        amount.setCellValueFactory(new PropertyValueFactory<Transaction,Double>("amount"));
        category.setCellValueFactory(new PropertyValueFactory<Transaction,String>("category"));
        sender.setCellValueFactory(new PropertyValueFactory<Transaction,String>("sender"));


        Database database = new Database("personalTransactions");
        this.observableList = FXCollections.observableArrayList();
        observableList.addAll(database.convertFiletoArrayListOfTransactions().getTransactionArrayList());
        System.out.println(observableList);
        transaction.setItems(observableList);
    }
}
