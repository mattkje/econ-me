package no.stud.ntnu.gruppe5.logic;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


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

    /**
     * Constructs an empty arrayList of type Transaction.
     */
    public TransactionList() {
        this.transactionArrayList = new ArrayList<>();
    }

    /**
     * Returns a String of all the Transaction objects in the TransactionList.
     * The method takes the size of the list and converts every single Transaction
     * object in the TransactionList as a String which is added to a StringBuilder.
     * For each Transaction object, there is a "\n" to return it in a "list" format.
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
     * checks if the Transaction objects inside transactionArrayList has a true isIncome field.
     * adds that Transaction to a list of Transactions that are income.
     *
     * @return returns an ArrayList of Transaction objects that are income
     */
    public List<Transaction> getTransactionsIncome() {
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
     * @return returns an ArrayList of Transaction objects that are expenses
     */
    public List<Transaction> getTransactionsExpenses() {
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
     * @return returns the newest Transaction
     */
    public Transaction getLatestTransaction() {
        if (transactionArrayList.isEmpty()) {
            return null;
        }
        return transactionArrayList.get(transactionArrayList.size() - 1);
    }

    /**
     * Makes a String of an object of Transaction so that it can be used in a database.
     *
     * @param transaction object of Transaction to make into String
     * @return returns a String with info of a Transaction
     */
    public String toStringFr(Transaction transaction) {
        return transaction.getDate() + ", " + transaction.getAmount()
                + ", " + transaction.getSender() + ", " + transaction.getDescription() + ", "
                + transaction.getCategory() + ", " + transaction.getIsIncome();
    }

    /**
     * returns the ArrayList of transactionArrayList.
     *
     * @return returns the ArrayList of Transaction objects
     */
    public List<Transaction> getTransactionArrayList() {
        return transactionArrayList;
    }

    /**
     * Gets Transaction by given month and year, it puts all the matching transactions in an
     * ArrayList of Transaction that will be returned.
     *
     * @param month month value, must be a number between 1-12. Month is 1 if given something else
     * @param year year value
     * @return returns an ArrayList of Transaction with the matching given conditions
     */
    public List<Transaction> getTransactionsByMonth(int month, int year) {
        ArrayList<Transaction> matchingTransactions = new ArrayList<>();
        for (Transaction transaction : transactionArrayList) {

            if (month < 1 || month > 12) {
                month = 1;
            }
            if (transaction.getDate().getMonth().getValue() == month
                    && transaction.getDate().getYear() == year) {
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
     *
     * @return returns a List of Double with all expenses of each category.
     */

    public List<Double> getExpensesByCategory() {
        ArrayList<Double> expensesByCategory = new ArrayList<>();
        expensesByCategory.add(-calculateRentExpenses());
        expensesByCategory.add(-calculateUtilitiesExpenses());
        expensesByCategory.add(-calculateFoodExpenses());
        expensesByCategory.add(-calculateInsuranceExpenses());
        expensesByCategory.add(-calculateKindergartenExpenses());
        expensesByCategory.add(-calculatePersonalCareExpenses());
        expensesByCategory.add(-calculateSubscriptionsExpenses());
        expensesByCategory.add(-calculateLuxuriesExpenses());
        expensesByCategory.add(-calculateSavingsExpenses());
        expensesByCategory.add(-calculateOtherExpenses());
        return expensesByCategory;
    }

    /**
     * Calculates the total rent.
     *
     * @return returns total rent
     */
    private double calculateRentExpenses() {
        double rent = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("rent") && !transaction.getIsIncome()) {
                rent += transaction.getAmount();
            }
        }
        return rent;
    }

    /**
     * Calculates the total utility expenses.
     *
     * @return returns the total utility expenses
     */
    private double calculateUtilitiesExpenses() {
        double utilities = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("utilities")
                    && !transaction.getIsIncome()) {
                utilities += transaction.getAmount();
            }
        }
        return utilities;
    }

    /**
     * Caulculates the total food expenses.
     *
     * @return returns the total food expenses
     */
    private double calculateFoodExpenses() {
        double food = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("food") && !transaction.getIsIncome()) {
                food += transaction.getAmount();
            }
        }
        return food;
    }

    /**
     * Calculates the total insurance expenses.
     *
     * @return returns the total insurance expenses
     */
    private double calculateInsuranceExpenses() {
        double insurance = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("insurance")
                    && !transaction.getIsIncome()) {
                insurance += transaction.getAmount();
            }
        }
        return insurance;
    }

    /**
     * Caulculates the total kindergarten expenses.
     *
     * @return returns the total kindergarten expenses
     */
    private double calculateKindergartenExpenses() {
        double kindergarden = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("kindergarden")
                    && !transaction.getIsIncome()) {
                kindergarden += transaction.getAmount();
            }
        }
        return kindergarden;
    }

    /**
     * Calculates the total personal care expenses.
     *
     * @return returns the total personal care expenses
     */
    private double calculatePersonalCareExpenses() {
        double personalCare = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("personal care")
                    && !transaction.getIsIncome()) {
                personalCare += transaction.getAmount();
            }
        }
        return personalCare;
    }

    /**
     * Calculates the total subscription expenses.
     *
     * @return returns the total subscription expenses
     */
    private double calculateSubscriptionsExpenses() {
        double subscriptions = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("subscriptions")
                    && !transaction.getIsIncome()) {
                subscriptions += transaction.getAmount();
            }
        }
        return subscriptions;
    }

    /**
     * Calculates the total luxuries expenses.
     *
     * @return returns the total luxuries expenses
     */
    private double calculateLuxuriesExpenses() {
        double luxuries = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("luxuries")
                    && !transaction.getIsIncome()) {
                luxuries += transaction.getAmount();
            }
        }
        return luxuries;
    }

    /**
     * Calculates the total savings expenses.
     *
     * @return returns total savings expenses
     */
    private double calculateSavingsExpenses() {
        double savings = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equals("savings") && !transaction.getIsIncome()) {
                savings += transaction.getAmount();
            }
        }
        return savings;
    }

    /**
     * Calculates the total other expenses.
     *
     * @return returns the total other expenses
     */
    private double calculateOtherExpenses() {
        double other = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (!transaction.getIsIncome()) {
                other += transaction.getAmount();
            }
        }
        return other;
    }

    /**
     * Returns a list of Doubles that represents each a category of income. It checks for matching
     * categories within all incomes and adds them up to be a single double.
     * That double is then put inside an ArrayList of Doubles that will
     * be able to show the user what he/she has earned last month.
     * If the category does not match any of the given categories,
     * the income will be put in other.
     *
     * @return returns an ArrayList of Double with all incomes of each category.
     */
    public List<Double> getIncomesByCategory() {
        ArrayList<Double> incomeByCategory = new ArrayList<>();
        double salary = 0;
        double investments = 0;
        double other = 0;
        for (Transaction transaction : getLastMonthExpensesAndIncome()) {
            if (transaction.getCategory().equalsIgnoreCase("work") && transaction.getIsIncome()) {
                salary += transaction.getAmount();
            } else if (transaction.getCategory().equalsIgnoreCase("investments")
                    && transaction.getIsIncome()) {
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
     * month budgeting. The method returns all Transactions within these limitations.
     *
     * @return returns an ArrayList of Transaction with the given month and year from user PC.
     */
    public List<Transaction> getLastMonthExpensesAndIncome() {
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
