package no.stud.ntnu.gruppe5.logic;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents the value of a company by value, and date to know when it was updated last.
 */
public class FinancialHealth {
    private String date;
    private double value;

    /**
     * Constructor of the FinancialHealth class. It contains information of date and value.
     *
     * @param date given date/time
     * @param value given value
     */
    public FinancialHealth(LocalDateTime date, double value) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        this.date = formatter.format(date);
        this.value = value;
    }

    /**
     * Reads a String from database format and makes it into an object of FinancialHealth.
     *
     * @param line String to be converted into an object of FinancialHealth
     * @return returns the object of FinancialHealth
     */
    public static FinancialHealth fromDatabaseFormat(String line) {
        // Splits the string into an array of values
        String[] values = line.split(",");
        // Parses the values and creates a new FinancialHealth object
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        LocalDateTime dateTime = LocalDateTime.parse(values[0], formatter);
        return new FinancialHealth(
                dateTime,
                Double.parseDouble(values[1])
        );
    }

    /**
     * Getter method of the value field.
     *
     * @return returns the value as double
     */
    public double getValue() {
        return this.value;
    }

    /**
     * Getter method of the date field.
     *
     * @return returns the date as String
     */
    public String getDate() {
        return this.date;
    }

    /**
     * Converts the object to a string to be added to a database.
     */
    public String toDatabaseFormat() {
        return this.getDate() + "," + this.value;
    }

}