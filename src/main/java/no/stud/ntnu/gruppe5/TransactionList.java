package no.stud.ntnu.gruppe5;

import java.util.ArrayList;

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
        this.transactionArrayList =  new ArrayList<Transaction>();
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

    /**
     * Makes a String of an object of Transaction so that it is readable
     * @param transaction object of Transaction to make into String
     * @return returns a String with info of a Transaction
     */
    public String toStringFr(Transaction transaction){
        return transaction.getDate() + ", " + transaction.getAmount() + ", " + transaction.getSender() + ", " +
                    transaction.getDescription() + ", " + transaction.getCategory() + ", " +transaction.getIsIncome();
    }

    public ArrayList<Transaction> getTransactionArrayList() {
        return transactionArrayList;
    }
}
