package no.stud.ntnu.gruppe5.logic;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;

/**
 * This class contains all necessary commands to read and write from text files.
 * The user saves data on these text files
 * and these methods make it easier for the rest of the code to function
 */
public class Database {

    // The filename without .txt
    private String fileName;

    /**
     * Constructor of an instance of a Database.
     *
     * @param fileName contains filename + txt to ensure the file is correct
     */
    public Database(String fileName) {
        this.fileName = fileName + ".txt";
    }

    /**
     * Allows for adding object as string to the database file.
     * Find the working directory and rewrites the file
     *
     * @param transaction transaction as string to be added
     */

    public void writeObjectToFile(Transaction transaction) {
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName(),
                    true);
            // Writes the object as a string using toDatabaseFormat()
            fileWriter.write(transaction.toDatabaseFormat());
            // Jumps to next line
            fileWriter.write("\n");
        } catch (IOException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        } finally {
            try {
                // Checks if the writes is empty and if not it removes it contents
                if (fileWriter != null) {
                    fileWriter.flush();
                    fileWriter.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Takes each line from a database and converts to object of type Transaction.
     */
    public TransactionList convertFiletoArrayListOfTransactions() {
        TransactionList transactionList = new TransactionList();
        try {
            BufferedReader reader = new BufferedReader(
                new FileReader(
                    "src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName()));
            String line = reader.readLine();

            while (line != null) {
                String[] fields = line.split(",");
                Transaction tempTransaction =
                    new Transaction(LocalDate.parse(fields[0]), fields[1], Double.parseDouble(fields[2]),
                        fields[3], fields[4], Boolean.parseBoolean(fields[5]));
                transactionList.addTransactions(tempTransaction);
                // Reads next line of text from an input source
                line = reader.readLine();
            }

            reader.close();
        } catch (
            IOException e) {
            e.printStackTrace();

        }
        return transactionList;
    }

    /**
     * Stores the data of a new user when the correct data is inputted.
     */
    public void createAccountAndStoreData(String username, String password) {
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName(),
                    true);
            // Writes the object as a string using toDatabaseFormat()
            fileWriter.write(username + "," + password);
            // Jumps to next line
            fileWriter.write("\n");
        } catch (IOException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        } finally {
            try {
                // Checks if the writes is empty and if not it removes it contents
                if (fileWriter != null) {
                    fileWriter.flush();
                    fileWriter.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Sums the value of the amount in any given Transaction database.
     */
    public double sumAmountInDatabase() {
        double sum = 0;
        for (Transaction i : this.convertFiletoArrayListOfTransactions().getTransactionArrayList()) {
            sum = sum + i.getAmount();
        }
        return sum;
    }

    /**
     * Sum the value of the amount in a given month.
     *
     * @param localDate date of month
     * @return sum of amount of a month
     */
    public double sumAmountByCustomMonth(LocalDate localDate) {
        double sum = 0;
        for (Transaction i : this.convertFiletoArrayListOfTransactions().getTransactionArrayList()) {
            if (i.getDate().getMonth() == localDate.getMonth()
                && i.getDate().getYear() == localDate.getYear()) {
                sum = sum + i.getAmount();
            }
        }
        return sum;
    }

    /**
     * Writes balance object to a file in the specified file location.
     * using fileWriter
     *
     * @param balance the balance object to be written to the file
     */
    public void writeBalanceObjectAsFile(Balance balance) {
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName(),
                    true);
            // Writes the object as a string using toDatabaseFormat()
            fileWriter.write(balance.toDatabaseFormat());
            // Jumps to next line
            fileWriter.write("\n");
        } catch (IOException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        } finally {
            try {
                // Checks if the writes is empty and if not it removes it contents
                if (fileWriter != null) {
                    fileWriter.flush();
                    fileWriter.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Reads a text file containing balance data in
     * database format and converts it into an ArrayList of Balance objects.
     *
     * @throws IOException if an I/O errors occurs while reading the file.
     */
    public void convertDatabaseToArraylistOfBalance() {
        ArrayList<Balance> balanceList = new ArrayList<Balance>();
        try {
            BufferedReader reader = new BufferedReader(
                new FileReader(
                    "src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName()));
            //
            String line = reader.readLine();

            while (line != null) {
                String[] fields = line.split(",");
                Balance tempBalance =
                    new Balance(LocalDate.parse(fields[0]), Double.parseDouble(fields[1]));
                balanceList.add(tempBalance);
                // Reads next line of text from an input source
                line = reader.readLine();
            }

            reader.close();
        } catch (
            IOException e) {
            e.printStackTrace();

        }
    }

    /**
     * Returns filename.
     *
     * @return filename as string.
     */
    public String getFileName() {
        return this.fileName;
    }

    public double getSumOfBalance(TransactionList transactionList) {
        double bulk = 0.00;
        for (int i = 0; i < transactionList.getTransactionsIncome().size(); i++) {
            bulk += transactionList.getTransactionsIncome().get(i).getAmount();
        }
        for (int i = 0; i < transactionList.getTransactionsExpenses().size(); i++) {
            bulk += transactionList.getTransactionsExpenses().get(i).getAmount();
        }

        return Double.parseDouble(String.format(Locale.US, "%.2f", bulk));
    }
}
