package no.stud.ntnu.gruppe5.logic;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class FinancialHealth {
    private String date;
    private double value;

    public FinancialHealth(LocalDateTime date, double value){
        this.date = getDateAndTime().toString();
        this.value = value;
    }

    public static FinancialHealth fromDatabaseFormat(String line) {
        // Splits the string into an array of values
        String[] values = line.split(",");
        // Parses the values and creates a new FinancialHealth object
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime dateTime = LocalDateTime.parse(values[0], formatter);
        return new FinancialHealth(
                dateTime,
                Double.parseDouble(values[1])
        );
    }

    public double getValue(){
        return this.value;
    }

    public String getDate(){
        return this.date;
    }

    public void newValue(double addedValue){
        value = addedValue;
    }

    public String getDateAndTime() {
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return formatter.format(dateTime);
    }

    /**
     * Converts the object to a string to be added to a database.
     */
    public String toDatabaseFormat() {
        return this.getDate() + "," + this.value;
    }
}