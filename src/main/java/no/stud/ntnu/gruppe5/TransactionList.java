package no.stud.ntnu.gruppe5;

import java.util.ArrayList;
import java.util.Collections;

/**
 * List containing all transactions. One list for each type of transaction (Invoice, Income and expenses).
 * This list is primarily used for displaying and summing all items value together to be used for calculations
 * further down the line
 */
public class TransactionList {
    // List of transactions
    private ArrayList<Transaction> transactionArrayList;

    /**
     * Constructs an empty arrayList of type Transaction
     */
    public TransactionList(){
        this.transactionArrayList = new ArrayList<>();
    }

    /**
     * Returns a String of all the Transaction objects in the TransactionList
     * @return a String that presents all transactions
     */
    public String getAllTransactionList() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < transactionArrayList.size(); i++) {
           Transaction transactions = getSingularTransaction(i);
           sb.append(toStringFr(transactions));
           sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Adds a Transaction to ArrayList transactionArrayList
     * @param transaction object of Transaction to add
     */
    public void addTransactions(Transaction transaction){
        transactionArrayList.add(transaction);
    }

    /**
     * Get method for a singular transaction
     * @param n chooses which transaction to get
     * @return returns an object of Transaction
     */
    public Transaction getSingularTransaction(int n){
        return transactionArrayList.get(n);
    }

    /**
     * Returns all Transaction objects that has the same date as inserted parameter and puts it in an ArrayList of
     * matchingTransactions
     * @param date the date you want to check for transactions
     * @return returns an ArrayList of matchingTransactions
     */
    public ArrayList<Transaction> getTransactionsByDate(String date) {
        ArrayList<Transaction> matchingTransactions = new ArrayList<>();
        for (Transaction transaction : transactionArrayList) {
            if (transaction.getDate().equals(date)) {
                matchingTransactions.add(transaction);
            }
        }
        return matchingTransactions;
    }

    public ArrayList<Transaction> getIncomeAndExpenses(){
        ArrayList<Transaction> income = new ArrayList<>();
        ArrayList<Transaction> expense = new ArrayList<>();
        for(Transaction transaction : transactionArrayList)
            if(transaction.getIsIncome()) income.add(transaction);
            else expense.add(transaction);
        return income;
    }

    /**
     * Has two int parameters that returns all the Transaction objects in the ArrayList of Transaction between those
     * values. Checks if given values are matching what is required to prevent errors from happening. This returns an
     * ArrayList of Transaction objects.
     * @param startValue the starting value of the range
     * @param endValue the ending value of the range
     * @return an ArrayList of Transaction object that falls within
     * the specified range, in reverse order
     *
     */
    public ArrayList<Transaction> getTransactionsInSpecificArea(int startValue, int endValue){
        ArrayList<Transaction> areaOfTransactions = new ArrayList<>();
        int n = endValue - startValue;
        if(n >= 0){
            if(n >= transactionArrayList.size()){
                n = transactionArrayList.size()-1;
            }
            for (int i = n;i >= 0; i--){
                areaOfTransactions.add(transactionArrayList.get(i));
            }
        }
        Collections.reverse(areaOfTransactions);
        return areaOfTransactions;
    }

    /**
     * checks if the Transaction objects inside transactionArrayList has a true isIncome field, then adds that
     * Transaction to a list of Transactions that are income.
     * @return returns the list of income
     */
    public ArrayList<Transaction> getTransactionsIncome(){
        ArrayList<Transaction> income = new ArrayList<>();
        for (Transaction transaction : transactionArrayList){
            if(transaction.getIsIncome()){
                income.add(transaction);
            }
        }
        return income;
    }

    /**
     * checks if the Transaction objects inside transactionArrayList has a false isIncome field, then adds that
     * Transaction to a list of Transactions that are expenses.
     * @return returns the list of expenses
     */
    public ArrayList<Transaction> getTransactionsExpenses(){
        ArrayList<Transaction> expense = new ArrayList<>();
        for (Transaction transaction : transactionArrayList){
            if(!transaction.getIsIncome()){
                expense.add(transaction);
            }
        }
        return expense;
    }

    /**
     * returns the newest Transaction object added to the ArrayList
     * @return returns a Transaction
     */
    public Transaction getLatestTransaction(){
        return this.getTransactionArrayList().get(-1);
    }

    /**
     * Makes a String of an object of Transaction so that it is readable
     * @param transaction object of Transaction to make into String
     * @return returns a String with info of a Transaction
     */
    public String toStringFr(Transaction transaction){
        return transaction.getDate() + ", " + transaction.getAmount() + ", " + transaction.getSender() + ", " +
                    transaction.getDescription() + ", " + transaction.getCategory() + ", " +transaction.getIsIncome();
    }

    /**
     * returns the ArrayList of transactionArrayList
     * @return the transactionArrayList
     */
    public ArrayList<Transaction> getTransactionArrayList() {
        return transactionArrayList;
    }
}
