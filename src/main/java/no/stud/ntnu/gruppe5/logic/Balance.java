package no.stud.ntnu.gruppe5.logic;

import java.time.LocalDate;

/**
 * Class representing account balance for a random given account
 * Contains date of balance and balance as double
 */

public class Balance {
    // DD - MM - YYYY
    private LocalDate date;
    // Balance as double
    private double balance;

    /**
     * Construcor for a single instance of balance
     * @param date - DD - MM - YYYY
     * @param balance as double
     */
    public Balance(LocalDate date, double balance){
        this.date = date;
        this.balance = balance;
    }

    public LocalDate getDate(){
        return this.date;
    }
    public double getBalance(){
        return this.balance;
    }

    /**
     * Converts object to a database friendly format - "," as splitter between parameters in object
     * Inverse conversion is done by the Database object
     * @return object as string with comma seperator
     */
    public String toDatabaseFormat(){
        return this.getDate() + "," + this.getBalance();
    }

    public double getSumOfBalance(TransactionList transactionList){
        for(int i = 0; i < transactionList.getTransactionsIncome().size(); i++){
            balance += transactionList.getTransactionsIncome().get(i).getAmount();
        }
        for(int i = 0; i < transactionList.getTransactionsExpenses().size(); i++){
            balance += transactionList.getTransactionsExpenses().get(i).getAmount();
        }
        return balance;
    }

    public LocalDate getNewestDateInTransactionList(TransactionList transactionList){
        return transactionList.getLatestTransaction().getDate();
    }
}
