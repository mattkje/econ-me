package no.stud.ntnu.gruppe5.logic;

import java.time.LocalDate;

/**
 * Creates one transaction with the following information.
 * Date - Amount - Sender information - Description - Category
 * All fields are required to be filled
 * This is a multi-purpose transaction meant to be used as
 * an expense and an income object
 */
public class Transaction {
    // Date of transaction
    // TODO: Finn ut om denne kan byttes ut med noe mer interaktivt. De kan faktisk skrive dato feil.
    // TODO: Eventuelt løses dette i GUI --> Bruk date picker
    private LocalDate date;
    // Description of transaction
    private String description;
    // Amount in NOK - Does not need to be negative if negative
    private double amount;
    // Category of the transaction as string
    // TODO: Finn ut om denne skal være streng eller en arraylist av kategorier
    // TODO: Kanskje bruke double istedet?
    private String category;
    // Name of sender - Company or person
    private String sender;
    // Checks if the value is positive or negative for the account
    private boolean isIncome;

    /**
     * Constructor for a single Transaction.
     *
     * @param date        Date as string
     * @param description Description as string
     * @param amount      Amount as whole number
     * @param category    Category of item as string
     * @param sender      Name of sender as string
     */
    public Transaction(LocalDate date, String description, double amount, String category,
                       String sender, boolean isIncome) {
        // TODO: Add exception handling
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
     * @return date as String
     */
    public LocalDate getDate() {
        return this.date;
    }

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
     * Returns a boolean value indicating whether transactionen is a income or not.
     *
     * @return true if the transaction is an income, false otherwise
     */
    public boolean getIsIncome() {
        return this.isIncome;
    }

    /**
     * Getter method for amount. Returns negative if isIncome is false
     *
     * @return amount as int
     */
    public double getAmount() {
        if (!isIncome) {
            this.amount = -this.amount;
        }
        return this.amount;
    }

    public double getAmountForDatabase() {
        return this.amount;
    }

    /**
     * Allows for amount to increase, addedAmount can only be positive.
     *
     * @param addedAmount amount to add
     */
    public void addAmount(double addedAmount) {
        if (addedAmount >= 0) {
            this.amount += addedAmount;
        }
    }

    /**
     * Allows for amount to decrease, reducedAmount can only be positive.
     *
     * @param reducedAmount amount to decrease
     */
    public void reduceAmount(double reducedAmount) {
        if (reducedAmount >= 0) {
            this.amount -= reducedAmount;
        }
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
     */
    public String toDatabaseFormat() {
        return this.getDateAsString() + "," + this.getDescription() + ","
            + this.getAmountForDatabase()
            + "," + this.getCategory() + "," + this.getSender() + "," + this.getIsIncome();
    }
}
