package no.stud.ntnu.gruppe5;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class FxmlFinanceController implements Initializable {

    public void logOut(ActionEvent event) throws IOException {
        Main m = new Main();
        m.reset();
        m.start(new Stage());
    }

    @FXML private TableView<Transaction> transaction;
    @FXML private TableColumn<Transaction,String> date;
    @FXML private TableColumn<Transaction,String> description;
    @FXML private TableColumn<Transaction,Double> amount;
    @FXML private TableColumn<Transaction,String>category;
    @FXML private TableColumn<Transaction,String> sender;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        date.setCellValueFactory(new PropertyValueFactory<Transaction,String>("date"));
        description.setCellValueFactory(new PropertyValueFactory<Transaction,String>("description"));
        amount.setCellValueFactory(new PropertyValueFactory<Transaction,Double>("amount"));
        category.setCellValueFactory(new PropertyValueFactory<Transaction,String>("category"));
        sender.setCellValueFactory(new PropertyValueFactory<Transaction,String>("sender"));


        Database database = new Database("personalTransactions");
        ObservableList<Transaction> observableList = FXCollections.observableArrayList();
        observableList.addAll(database.convertFiletoArrayListOfTransactions().getTransactionArrayList());
        System.out.println(observableList);
        transaction.setItems(observableList);
    }

}
