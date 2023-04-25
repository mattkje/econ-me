package no.stud.ntnu.gruppe5.logic;

import java.time.LocalDate;

/**
 * Creates one transaction with the following information.
 * Date - Amount - Sender information - Description - Category - Income or expense
 * All fields are required to be filled
 * This is a multipurpose transaction meant to be used as
 * an expense or an income object
 */
public class Transaction {
    // Date of transaction as LocalDate
    private final LocalDate date;
    // Description of transaction
    private final String description;
    // Amount of the transaction as double
    private double amount;
    // Category of the transaction as string
    private final String category;
    // Name of sender - Company or person
    private final String sender;
    // Checks if the value is positive or negative for the account
    private final boolean isIncome;

    /**
     * Constructor for a single Transaction.
     *
     * @param date        Date as LocalDate
     * @param description Description as string
     * @param amount      Amount as double value
     * @param category    Category of item as string
     * @param sender      Name of sender as string
     * @param isIncome    true if income, false if expense
     */
    public Transaction(LocalDate date, String description, double amount, String category,
                       String sender, boolean isIncome) {
        this.date = date;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.sender = sender;
        this.isIncome = isIncome;
    }

    /**
     * Getter method for date.
     *
     * @return date as LocalDate
     */
    public LocalDate getDate() {
        return this.date;
    }

    /**
     * Getter method for date to String.
     *
     * @return date as String
     */
    public String getDateAsString() {
        return this.date.toString();
    }

    /**
     * Getter method for description.
     *
     * @return description as String
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Returns a boolean value indicating whether the transaction is an income or not.
     *
     * @return true if the transaction is an income, false if the transaction is an expense
     */
    public boolean getIsIncome() {
        return this.isIncome;
    }

    /**
     * Getter method for amount. Returns negative if isIncome is false.
     *
     * @return amount as double
     */
    public double getAmount() {
        if (!isIncome) {
            this.amount = -this.amount;
        }
        return this.amount;
    }

    /**
     * Getter method for amount. Returns the true amount of the amount double value.
     *
     * @return amount as double
     */
    public double getAmountForDatabase() {
        return this.amount;
    }

    /**
     * Getter method for category.
     *
     * @return category as String
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * Getter method for sender.
     *
     * @return sender as String
     */
    public String getSender() {
        return this.sender;
    }

    /**
     * Converts the object to a string to be added to a database.
     *
     * @return returns the object as a String into database format
     */
    public String toDatabaseFormat() {
        return this.getDateAsString() + "," + this.getDescription() + ","
            + this.getAmountForDatabase()
            + "," + this.getCategory() + "," + this.getSender() + "," + this.getIsIncome();
    }
}
