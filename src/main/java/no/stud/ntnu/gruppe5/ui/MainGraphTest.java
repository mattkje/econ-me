package no.stud.ntnu.gruppe5.ui;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;

public class MainGraphTest extends Application {
    @FXML
    final static String april = "April";
    final static String may = "May";
    final static String june = "June";


    @Override
    public void start(Stage stage) {
        stage.setTitle("Economy of Haakon");
        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        final BarChart<String, Number> bc =
                new BarChart<String, Number>(xAxis, yAxis);
        bc.setTitle("Haakon Life");
        xAxis.setLabel("Month");
        yAxis.setLabel("Value");


        XYChart.Series series1 = new XYChart.Series();
        series1.setName("Income");
        //getTransactionIncome() from TransactionList.java
        series1.getData().add(new XYChart.Data(april, 300));
        //yValue = getIncome and month; getMonth
        series1.getData().add(new XYChart.Data(may, 200 ));
        series1.getData().add(new XYChart.Data(june, 300));
        //Series1.getData().add(new XYChart.Data(Month, value)), Incomes

        XYChart.Series series2 = new XYChart.Series();
        series2.setName("Expences");
        //getTransactionExpenses() from TransactionList.java
        series2.getData().add(new XYChart.Data(april, 182));
        series2.getData().add(new XYChart.Data(may, 190));
        series2.getData().add(new XYChart.Data(june, 360));
        //series2.getData().add(new XYChart.Data(Month, value));


        Scene scene = new Scene(bc,800,600);
        bc.getData().addAll(series1, series2); //Di XIE = gay
        //Gap between graphs
        bc.setBarGap(10);
        //Gap between graph 0.0 to graph
        bc.setCategoryGap(100);
        bc.maxWidth(0);

        stage.setScene(scene);
        stage.show();

    }

    //public static void Main(String[] args) {
        //launch(args);
    //}
}