package no.stud.ntnu.gruppe5.logic;

import java.time.LocalDate;

/**
 * Class representing account balance for a random given account
 * Contains date of balance from LocalDate based on last transaction done
 * and a blance as a double to allows for decimals.
 * Only the latest balance will be saved in the document
 */
public class Balance {
    // DD - MM - YYYY
    private LocalDate date;
    // Balance as double
    private double bulk;

    /**
     * Construcor for a single instance of balance.
     *
     * @param date    - DD - MM - YYYY
     * @param balance as double
     */
    public Balance(LocalDate date, double balance) {
        this.date = date;
        this.bulk = balance;
    }

    public LocalDate getDate() {
        return this.date;
    }

    public double getBalance() {
        return this.bulk;
    }

    /**
     * Converts object to a database friendly format - "," as splitter between parameters in object.
     * Inverse conversion is done by the Database object
     *
     * @return object as string with comma seperator
     */
    public String toDatabaseFormat() {
        return this.getDate() + "," + this.getBalance();
    }

    /**
     * Gets all transactions from TransactionList, adds income and decreases with expenses.
     * @param transactionList List of Transaction objects.
     * @return returns bulk after doing the math of adding incomes and expenses.
     */
    public double getSumOfBalance(TransactionList transactionList) {
        for (int i = 0; i < transactionList.getTransactionsIncome().size(); i++) {
            bulk += transactionList.getTransactionsIncome().get(i).getAmount();
        }
        for (int i = 0; i < transactionList.getTransactionsExpenses().size(); i++) {
            bulk += transactionList.getTransactionsExpenses().get(i).getAmount();
        }
        return bulk;
    }

    /**
     * Gets the latest date of the latest transaction.
     * @param transactionList List of Transaction objets.
     * @return returns a LocalDate of the newest transaction date.
     */
    public LocalDate getNewestDateInTransactionList(TransactionList transactionList) {
        return transactionList.getLatestTransaction().getDate();
    }

}
