package no.stud.ntnu.gruppe5.logic;


import java.io.*;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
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
                new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName(), true);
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

    public void replaceFile(TransactionList transaction){
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                    new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName(),
                            false);
            // Writes the object as a string using toDatabaseFormat()
            for(Transaction transaction1 : transaction.getTransactionArrayList()){
                fileWriter.write(transaction1.toDatabaseFormat());
                fileWriter.write("\n");
                fileWriter.flush();
            }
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

    public void deleteTransaction(Transaction transaction){
        TransactionList newTransactionList = new TransactionList();
        for(Transaction transaction1 : convertFiletoArrayListOfTransactions().getTransactionArrayList()) {
            if (!transaction1.getCategory().equals(transaction.getCategory()) &&
                    transaction1.getDate() != transaction.getDate() && !transaction1.getDescription().equals(transaction.getDescription())) {
                newTransactionList.addTransactions(transaction1);
            }else{
                convertFiletoArrayListOfTransactions().getTransactionArrayList().remove(transaction1);
            }
        }
        replaceFile(newTransactionList);
    }


    /*
    public void deleteTransaction(Transaction transaction){
        BufferedReader bufferedReader = null;
        BufferedWriter bufferedWriter = null;
        try {
            // Sets file location
            bufferedReader =
                    new BufferedReader(new FileReader("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName()));
            bufferedWriter =
                    new BufferedWriter(new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName() + ".new"));
            // Writes the object as a string using toDatabaseFormat()
            TransactionList transactionList = convertFiletoArrayListOfTransactions();
            Transaction transaction3 = new Transaction(LocalDate.now(), null, 0, null, null, false);
            Transaction transaction2 = transaction3;
            for(Transaction transaction1 : transactionList.getTransactionArrayList()){
                if(transaction1.equals(transaction)){
                    transaction2 = transaction1;
                }
            }
            String transactionString = transaction2.toDatabaseFormat();
            String line;
            while((line = bufferedReader.readLine()) != null){
                String[] parts = line.split("\n");
                for(String part : parts){
                    if(!part.equals(transactionString)) {
                        bufferedWriter.write(line.trim() + System.lineSeparator());
                    }
                }
            }

            File newFile = new File("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName() + ".new");

        } catch (IOException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        }
    }
     */

    public void deleteTransaction(Transaction transaction){
        TransactionList transactionList = convertFiletoArrayListOfTransactions();
        for(Transaction transaction1 : transactionList.getTransactionArrayList()) {
            if (transaction1.getIsIncome() == transaction.getIsIncome() && transaction1.getCategory().equals(transaction.getCategory()) &&
            transaction1.getAmount() == transaction.getAmount() && transaction1.getSender().equals(transaction.getSender()) &&
            transaction1.getDate() == transaction.getDate() && transaction1.getDescription().equals(transaction.getDescription())) {
                transactionList.deleteTransaction(transaction);
            }
        }
        System.out.println(transactionList.getTransactionArrayList().toString());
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

    public ArrayList<String> writeBudgetDatabaseToArrayListString(){
        ArrayList<String> budgetList = new ArrayList<String>();
        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader(
                            "src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName()));
            String line = reader.readLine();
            String[] fields = line.split(",");
            for (String f: fields) {
                budgetList.add(f);
            }
            reader.close();
        } catch (
                IOException e) {
            e.printStackTrace();
        }
        return budgetList;
    }

    public void writeBudgetToDatabase(ArrayList<String> budgetList ){
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                    new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName(),
                            false);
            // Writes the object as a string using toDatabaseFormat()
            for (String s : budgetList){
                fileWriter.write(s);
            }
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
    public ArrayList<CalendarActivity> convertFiletoArrayListOfActivities() {
        ArrayList<CalendarActivity> activityList = new ArrayList<CalendarActivity>();
        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader(
                            "src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName()));
            String line = reader.readLine();

            while (line != null) {
                String[] fields = line.split(",");
                CalendarActivity tempActivity =
                        new CalendarActivity(LocalDate.parse(fields[0]), fields[1], fields[2]);
                activityList.add(tempActivity);
                // Reads next line of text from an input source
                line = reader.readLine();
            }

            reader.close();
        } catch (
                IOException e) {
            e.printStackTrace();

        }
        return activityList;
    }

    public void writeActivityToFile(CalendarActivity calendarActivity) {
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                    new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName(),
                            true);
            // Writes the object as a string using toDatabaseFormat()
            fileWriter.write(calendarActivity.getDate()+"," +calendarActivity.getActivityTitle()+","+calendarActivity.getActivity());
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

    public void writeFinancialHealthToFile(FinancialHealth financialHealth) {
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                    new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName(),
                            true);
            // Writes the object as a string using toDatabaseFormat()
            fileWriter.write(financialHealth.toDatabaseFormat());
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

    public List<FinancialHealth> readFinancialHealthFromFile() {
        List<FinancialHealth> financialHealthList = new ArrayList<>(10);
        BufferedReader bufferedReader = null;
        try {
            // Sets file location
            bufferedReader = new BufferedReader(new FileReader("src/main/resources/no/stud/ntnu/gruppe5/databases/" + this.getFileName()));
            String line = bufferedReader.readLine();
            while (line != null) {
                // Converts the line read from the file to a FinancialHealth object
                FinancialHealth financialHealth = FinancialHealth.fromDatabaseFormat(line);
                // Adds the FinancialHealth object to the list
                financialHealthList.add(financialHealth);
                line = bufferedReader.readLine();
            }
        } catch (IOException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        } finally {
            try {
                // Closes the reader
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return financialHealthList;
    }

    public void writeCurrencyToFile(String currency) throws IOException {
        FileWriter writer = null;
        writer = new FileWriter("src/main/resources/no/stud/ntnu/gruppe5/databases/currency.txt");
        writer.write(currency);
        writer.close();
    }

}
