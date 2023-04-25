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
     * Find the working directory and rewrites the file, this method only works
     * for objects of Transaction.
     *
     * @param transaction transaction that will be written as String to the designated txt file.
     */

    public void writeObjectToFile(Transaction transaction) {
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                new FileWriter("Data/DataFiles/" + this.getFileName(), true);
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
     * Allows for rewriting a txt file to an object of TransactionList.
     * First it finds the location to be replaced, then writes a line of each Transaction
     * from TransactionList.
     *
     * @param transaction Object of TransactionList to replace the old TransactionList
     *                    in the chosen txt file
     */
    public void replaceFile(TransactionList transaction){
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                    new FileWriter("Data/DataFiles/" + this.getFileName(),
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

    public void deleteActivity(CalendarActivity calendarActivity){
        ArrayList<CalendarActivity> calendarActivityArrayList = new ArrayList<>();
        for(CalendarActivity calendarActivity1 : convertFiletoArrayListOfActivities()){
            if(!calendarActivity1.getActivityTitle().equals(calendarActivity.getActivityTitle()) &&
            !calendarActivity1.getActivity().equals(calendarActivity.getActivity()) &&
            !calendarActivity1.getDate().equals(calendarActivity.getDate())){
                calendarActivityArrayList.add(calendarActivity1);
            }else{
                convertFiletoArrayListOfActivities().remove(calendarActivity1);
            }
        }
        replaceActivity(calendarActivityArrayList);
    }

    /**
     * Takes each line from a database and converts to object of type Transaction.
     */
    public TransactionList convertFiletoArrayListOfTransactions() {
        TransactionList transactionList = new TransactionList();
        try {
            BufferedReader reader = new BufferedReader(
                new FileReader(
                        "Data/DataFiles/" + this.getFileName()));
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
                            "Data/DataFiles/" + this.getFileName()));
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
                    new FileWriter("Data/DataFiles/" + this.getFileName(),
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
                            "Data/DataFiles/" + this.getFileName()));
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

    public void replaceActivity(ArrayList<CalendarActivity> calendarActivities){
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter("Data/DataFiles/" + this.getFileName(), false);
            for(CalendarActivity calendarActivity : calendarActivities){
                fileWriter.write(calendarActivity.getDate()+"," +calendarActivity.getActivityTitle()+","+calendarActivity.getActivity());
                fileWriter.write("\n");
            }

        } catch (IOException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        }finally{
            try{
                if(fileWriter != null){
                    fileWriter.flush();
                    fileWriter.close();
                }
            }catch(IOException e){
                e.printStackTrace();
            }
        }

    }

    public void writeActivityToFile(CalendarActivity calendarActivity) {
        FileWriter fileWriter = null;
        try {
            // Sets file location
            fileWriter =
                    new FileWriter("Data/DataFiles/" + this.getFileName(),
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
                    new FileWriter("Data/DataFiles/" + this.getFileName(),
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
            bufferedReader = new BufferedReader(new FileReader("Data/DataFiles/" + this.getFileName()));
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
        writer = new FileWriter("Data/DataFiles/currency.txt");
        writer.write(currency);
        writer.close();
    }

}
