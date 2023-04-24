package no.stud.ntnu.gruppe5.logic;

import java.util.ArrayList;
import java.util.Collections;
import java.time.LocalDate;

/**
 * List containing all transactions.
 * One list for each type of transaction (Invoice, Income and expenses).
 * This list is primarily used for displaying
 * and summing all items value together to be used for calculations
 * further down the line
 */
public class TransactionList {
    // List of transactions
    private ArrayList<Transaction> transactionArrayList;
    private ArrayList<Transaction> income;

    /**
     * Constructs an empty arrayList of type Transaction.
     */
    public TransactionList() {
        this.transactionArrayList = new ArrayList<>();
    }

    public void deleteTransaction(Transaction transaction){
        transactionArrayList.remove(transaction);
    }


    /**
     * Returns a String of all the Transaction objects in the TransactionList.
     *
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
     * Adds a Transaction to ArrayList transactionArrayList.
     *
     * @param transaction object of Transaction to add
     */
    public void addTransactions(Transaction transaction) {
        transactionArrayList.add(transaction);
    }

    /**
     * Get method for a singular transaction.
     *
     * @param n chooses which transaction to get
     * @return returns an object of Transaction
     */
    public Transaction getSingularTransaction(int n) {
        return transactionArrayList.get(n);
    }

    /**
     * Returns all Transaction objects.
     * that have the same date as inserted parameter and puts it in an ArrayList of
     * matchingTransactions
     *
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
     * Two int parameters that returns all the Transaction objects in the ArrayList of Transaction.
     * between those values.
     * Checks if given values are matching
     * what is required to prevent errors from happening. This returns an
     * ArrayList of Transaction objects.
     *
     * @param startValue the starting value of the range
     * @param endValue   the ending value of the range
     * @return an ArrayList of Transaction object that falls within the specified range, in reverse
     */
    public ArrayList<Transaction> getTransactionsInSpecificArea(int startValue, int endValue) {
        ArrayList<Transaction> areaOfTransactions = new ArrayList<>();
        int n = endValue - startValue;
        if (n >= 0) {
            if (n >= transactionArrayList.size()) {
                n = transactionArrayList.size() - 1;
            }
            for (int i = n; i >= 0; i--) {
                areaOfTransactions.add(transactionArrayList.get(i));
            }
        }
        Collections.reverse(areaOfTransactions);
        return areaOfTransactions;
    }

    /**
     * checks if the Transaction objects inside transactionArrayList has a true isIncome field.
     * adds that Transaction to a list of Transactions that are income.
     *
     * @return returns the list of income
     */
    public ArrayList<Transaction> getTransactionsIncome() {
        ArrayList<Transaction> income = new ArrayList<>();
        for (Transaction transaction : transactionArrayList) {
            if (transaction.getIsIncome()) {
                income.add(transaction);
            }
        }
        return income;
    }

    /**
     * checks if the Transaction objects inside transactionArrayList has a false isIncome field.
     * then adds that Transaction to a list of Transactions that are expenses.
     *
     * @return returns the list of expenses
     */
    public ArrayList<Transaction> getTransactionsExpenses() {
        ArrayList<Transaction> expense = new ArrayList<>();
        for (Transaction transaction : transactionArrayList) {
            if (!transaction.getIsIncome()) {
                expense.add(transaction);
            }
        }
        return expense;
    }

    /**
     * returns the newest Transaction object added to the ArrayList.
     *
     * @return returns a Transaction
     */
    public Transaction getLatestTransaction() {
        return this.getTransactionArrayList().get(-1);
    }

    /**
     * Makes a String of an object of Transaction so that it is readable.
     *
     * @param transaction object of Transaction to make into String
     * @return returns a String with info of a Transaction
     */
    public String toStringFr(Transaction transaction) {
        return transaction.getDate() + ", " + transaction.getAmount() + ", " + transaction.getSender()
            + ", " + transaction.getDescription() + ", "
            + transaction.getCategory() + ", " + transaction.getIsIncome();
    }

    /**
     * returns the ArrayList of transactionArrayList.
     *
     * @return the transactionArrayList
     */
    public ArrayList<Transaction> getTransactionArrayList() {
        return transactionArrayList;
    }

    /**
     * Gets Transaction by given month and year, it puts all the matching transactions in an
     * ArrayList of Transaction that will be returned.
     * @param month month value, must be a number between 1-12. Month is 1 if given something else
     * @param year year value
     * @return returns an ArrayList of Transaction with the matching given conditions
     */
    public ArrayList<Transaction> getTransactionsByMonth(int month, int year) {
        ArrayList<Transaction> matchingTransactions = new ArrayList<>();
        for (Transaction transaction : transactionArrayList) {
            if(month < 1 || month > 12){
                month = 1;
            }
            if (transaction.getDate().getMonth().getValue() == month &&
                    transaction.getDate().getYear() == year) {
                matchingTransactions.add(transaction);
            }
        }
        return matchingTransactions;
    }

    /**
     * Returns a list of Doubles that represents each a category of payment. It checks for matching
     * categories within all expenses and adds them up to be a single double. That double is then
     * put inside an ArrayList of Doubles that will be able to show the user what he/she has
     * spent their money on last month. If the category does not match any of the given categories,
     * the expense will be put in other.
     * @return returns an ArrayList of Double with all expenses of each category.
     */
    public ArrayList<Double> getExpensesByCategory() {
        double other = 0;
        double savings = 0;
        double rent = 0;
        double utilities = 0;
        double food = 0;
        double insurance = 0;
        double kindergarden = 0;
        double personalCare = 0;
        double subscriptions = 0;
        double luxuries = 0;
        ArrayList<Double> expensesByCategory = new ArrayList<>();
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("rent") && !transaction.getIsIncome()) {
                rent = transaction.getAmount();
            }else if (transaction.getCategory().equalsIgnoreCase("utilities") &&
                    !transaction.getIsIncome()) {
                utilities += transaction.getAmount();
            } else if (transaction.getCategory().equalsIgnoreCase("food") && !transaction.getIsIncome()) {
                food = transaction.getAmount();
            }else if (transaction.getCategory().equalsIgnoreCase("insurance") &&
                    !transaction.getIsIncome()) {
                insurance += transaction.getAmount();
            } else if (transaction.getCategory().equalsIgnoreCase("kindergarden") &&
                    !transaction.getIsIncome()) {
                kindergarden += transaction.getAmount();
            } else if (transaction.getCategory().equalsIgnoreCase("personal care") &&
                    !transaction.getIsIncome()) {
                personalCare += transaction.getAmount();
            } else if (transaction.getCategory().equalsIgnoreCase("subscriptions") &&
                    !transaction.getIsIncome()) {
                subscriptions += transaction.getAmount();
            } else if (transaction.getCategory().equalsIgnoreCase("luxuries") &&
                    !transaction.getIsIncome()) {
                luxuries += transaction.getAmount();
            } else if (transaction.getCategory().equalsIgnoreCase("savings") &&
                    !transaction.getIsIncome()) {
                savings += transaction.getAmount();
            } else {
                if (!transaction.getIsIncome()) {
                    other += transaction.getAmount();
                }
            }

        }
        expensesByCategory.add(-rent);
        expensesByCategory.add(-utilities);
        expensesByCategory.add(-food);
        expensesByCategory.add(-insurance);
        expensesByCategory.add(-kindergarden);
        expensesByCategory.add(-personalCare);
        expensesByCategory.add(-subscriptions);
        expensesByCategory.add(-luxuries);
        expensesByCategory.add(-savings);
        expensesByCategory.add(-other);
        return expensesByCategory;
    }

    /**
     * Returns a list of Doubles that represents each a category of income. It checks for matching
     * categories within all incomes and adds them up to be a single double. That double is then
     * put inside an ArrayList of Doubles that will be able to show the user what he/she has
     * earned last month. If the category does not match any of the given categories,
     * the income will be put in other.
     * @return returns an ArrayList of Double with all incomes of each category.
     */
    public ArrayList<Double> getIncomesByCategory() {
        ArrayList<Double> incomeByCategory = new ArrayList<>();
        double salary = 0;
        double investments = 0;
        double other = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("work") && transaction.getIsIncome()) {
                salary += transaction.getAmount();
            } else if (transaction.getCategory().equalsIgnoreCase("investments") &&
                    transaction.getIsIncome()) {
                investments += transaction.getAmount();
            } else {
                if (transaction.getIsIncome()) {
                    other += transaction.getAmount();
                }
            }
        }
        incomeByCategory.add(salary);
        incomeByCategory.add(investments);
        incomeByCategory.add(other);
        return incomeByCategory;
    }

    /**
     * Checks for internal month and year on personal PC to be used to calculate the users last
     * month budgeting. The method returns all Transactions within these limitations
     * @return returns an ArrayList of Transaction with the given month and year from user PC.
     */
    public ArrayList<Transaction> getLastMonthExpensesAndIncome() {
        int year = 0;
        int month = 0;
        if (LocalDate.now().getMonth().getValue() - 1 == 0) {
            year = LocalDate.now().getYear() - 1;
            month = 12;
        } else {
            year = LocalDate.now().getYear();
            month = LocalDate.now().getMonthValue();
        }
        return getTransactionsByMonth(month, year);
    }
}
