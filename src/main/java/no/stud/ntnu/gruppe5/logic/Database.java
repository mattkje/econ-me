package no.stud.ntnu.gruppe5.logic;


import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * This class contains all necessary commands to read and write from text files.
 * The user saves data on these text files
 * and these methods make it easier for the rest of the code to function
 */
public class Database {

    // The filename without .txt
    private String fileName;
    private static final Logger logger = Logger.getLogger(Database.class.getName());
    private String errorMessage = "An error has occurred";
    private String path = "Data/DataFiles/";

    /**
     * Constructor of an instance of a Database.
     *
     * @param fileName contains filename + txt to ensure the file is correct
     */
    public Database(String fileName) {
        this.fileName = fileName + ".txt";
    }

    /**
     * Returns filename.
     *
     * @return filename as string.
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * Allows for adding object as string to the database file.
     * Find the working directory and rewrites the file, this method only works
     * for objects of Transaction.
     *
     * @param transaction transaction that will be written as String to the designated txt file.
     */

    public void writeObjectToFile(Transaction transaction) {
        try (FileWriter fileWriter = new FileWriter(path + this.getFileName(), true)) {
            // Writes the object as a string using toDatabaseFormat()
            fileWriter.write(transaction.toDatabaseFormat());
            // Jumps to next line
            fileWriter.write("\n");
        } catch (IOException e) {
            logger.log(Level.SEVERE, errorMessage, e);
            e.printStackTrace();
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
        try (FileWriter fileWriter = new FileWriter(path + this.getFileName(), false)) {
            // Writes the object as a string using toDatabaseFormat()
            for(Transaction transaction1 : transaction.getTransactionArrayList()){
                fileWriter.write(transaction1.toDatabaseFormat());
                fileWriter.write("\n");
                fileWriter.flush();
            }
        } catch (IOException e) {
            logger.log(Level.SEVERE, errorMessage, e);
            e.printStackTrace();
        }
    }

    /**
     * This method makes a new TransactionList object that replaces the current one in the txt database.
     * The method does this by checking all Transaction objects in the current TransactionList and
     * makes a new TransactionList by adding every single Transaction that is not equal the one given
     * to the method parameter.
     *
     * @param transaction Transaction object to be deleted from database
     */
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

    /**
     * This method makes a new ActivityArrayList object that replaces the current one in the txt database.
     * The method does this by checking all CalendarActivity objects in the current ActivityList and
     * makes a new ActivityArrayList by adding every single CalendarActivity that is not equal the one given
     * to the method parameter.
     *
     * @param calendarActivity CalendarActivity object to be deleted from database
     */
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
     * This method reads of a txt file in the database and converts that into an object of
     * TransactionList. It does this by reading each line and making them a String, then splitting
     * each line by ",". The code then takes all the info and makes an object of Transaction for
     * each line.
     *
     * @return returns an object of TransactionList which is filled with Transaction objects
     */
    public TransactionList convertFiletoArrayListOfTransactions() {
        TransactionList transactionList = new TransactionList();
        try (BufferedReader reader = new BufferedReader(new FileReader(path + this.getFileName()))){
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
        } catch (
                IOException e) {
            e.printStackTrace();
        }
        return transactionList;
    }

    /**
     * Sums the value of the amount in any given Transaction database.
     *
     * @return returns the sum of the amounts of all Transaction objects in the current ListTransaction
     */
    public double sumAmountInDatabase() {
        double sum = 0;
        for (Transaction i : this.convertFiletoArrayListOfTransactions().getTransactionArrayList()) {
            sum = sum + i.getAmount();
        }
        return sum;
    }

    /**
     * Gets the sum of the user's balance by calculating the sum of all income minus the
     * sum of all expenses.
     *
     * @param transactionList TransactionList object to be calculated
     * @return returns a double containing the balance sum
     */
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

    /**
     * This method reads the database txt, gets each line of the txt and splits them by ",".
     * Then adds all splits into a List of Strings.
     *
     * @return returns a list of all budget info in database
     */
    public List<String> writeBudgetDatabaseToArrayListString(){
        List<String> budgetList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path + this.getFileName()))) {
            String line = reader.readLine();
            String[] fields = line.split(",");
            budgetList.addAll(Arrays.asList(fields));
        } catch (IOException e) {
            logger.log(Level.SEVERE, errorMessage, e);
            e.printStackTrace();
        }
        return budgetList;
    }

    /**
     * This method takes in a String List as a parameter to write it into the database txt.
     * It writes each of the Strings in this list into the database and replaces the one already
     * in the database.
     *
     * @param budgetList A list of String that contains information on the budget
     */
    public void writeBudgetToDatabase(List<String> budgetList){
        try (FileWriter fileWriter = new FileWriter(path + this.getFileName(), false)) {
            // Writes the object as a string using toDatabaseFormat()
            for (String s : budgetList){
                fileWriter.write(s);
            }
            // Jumps to next line
            fileWriter.write("\n");
        } catch (IOException e) {
            logger.log(Level.SEVERE, errorMessage, e);
            e.printStackTrace();
        }
    }

    /**
     * This method reads of a Database txt and adds the activities into a list of activities.
     * It does this by reading each line of the txt as a String, then splits these Strings by ",".
     * Each "," gives a field of a CalendarActivity, the method then creates a CalendarActivity object
     * of each line and lastly puts them all into a List.
     *
     * @return returns the List of Calendar Activity objects in the database txt file
     */
    public List<CalendarActivity> convertFiletoArrayListOfActivities() {
        List<CalendarActivity> activityList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path + this.getFileName()))){
            String line = reader.readLine();

            while (line != null) {
                String[] fields = line.split(",");
                CalendarActivity tempActivity =
                        new CalendarActivity(LocalDate.parse(fields[0]), fields[1], fields[2]);
                activityList.add(tempActivity);
                // Reads next line of text from an input source
                line = reader.readLine();
            }
        } catch (
                IOException e) {
            e.printStackTrace();

        }
        return activityList;
    }

    /**
     * This method replaces the database txt file's content with the inserted List of CalendarActivity.
     *
     * @param calendarActivities List of CalendarActivity to replace the current database txt
     */
    public void replaceActivity(List<CalendarActivity> calendarActivities){
        try (FileWriter fileWriter = new FileWriter(path + this.getFileName(), false)) {
            for(CalendarActivity calendarActivity : calendarActivities){
                fileWriter.write(calendarActivity.getDate()+"," +calendarActivity.getActivityTitle()+","+calendarActivity.getActivity());
                fileWriter.write("\n");
            }
        } catch (IOException e) {
            logger.log(Level.SEVERE, errorMessage, e);
            e.printStackTrace();
        }
    }

    /**
     * Writes a single CalendarActivity object into the designated database path. It is saved
     * in the database by get methods and "," as splits. For each new CalendarActivity a "\n" is added.
     *
     * @param calendarActivity The CalendarActivity object to be added to the database
     */
    public void writeActivityToFile(CalendarActivity calendarActivity) {
        try (FileWriter fileWriter = new FileWriter(path + this.getFileName(), true)) {
            // Writes the object as a string using toDatabaseFormat()
            fileWriter.write(calendarActivity.getDate()+"," +calendarActivity.getActivityTitle()+","+calendarActivity.getActivity());
            // Jumps to next line
            fileWriter.write("\n");
        } catch (IOException e) {
            logger.log(Level.SEVERE, errorMessage, e);
            e.printStackTrace();
        }
    }

    /**
     * Writes a single FinancialHealth object into the designated database path. It is saved
     * in the database by get methods and "," as splits. For each new FinancialHealth a "\n" is added.
     *
     * @param financialHealth The FinancialHealth object to be added to the database
     */
    public void writeFinancialHealthToFile(FinancialHealth financialHealth) {
        try (FileWriter fileWriter = new FileWriter(path + this.getFileName(), true)){
            // Writes the object as a string using toDatabaseFormat()
            fileWriter.write(financialHealth.toDatabaseFormat());
            // Jumps to next line
            fileWriter.write("\n");
        } catch (IOException e) {
            logger.log(Level.SEVERE, errorMessage, e);
            e.printStackTrace();
        }
    }

    /**
     * This method reads the FinancialHealth database and returns a List of FinancialHealth objects.
     * It does this by reading each line, then making a new object of FinancialHealth. The object is then
     * added to a List of FinancialHealth that is returned in the end.
     *
     * @return returns all FinancialHealth objects saved in the database into a List
     */
    public List<FinancialHealth> readFinancialHealthFromFile() {
        List<FinancialHealth> financialHealthList = new ArrayList<>(10);
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path + this.getFileName()))) {
            // Sets file location
            String line = bufferedReader.readLine();
            while (line != null) {
                // Converts the line read from the file to a FinancialHealth object
                FinancialHealth financialHealth = FinancialHealth.fromDatabaseFormat(line);
                // Adds the FinancialHealth object to the list
                financialHealthList.add(financialHealth);
                line = bufferedReader.readLine();
            }
        } catch (IOException e) {
            logger.log(Level.SEVERE, errorMessage, e);
            e.printStackTrace();
        }
        return financialHealthList;
    }

    /**
     * This method writes a String of currency into the currency database txt file.
     *
     * @param currency Currency to be added to the database
     */
    public void writeCurrencyToFile(String currency) throws IOException {
        try(FileWriter writer = new FileWriter(path + "currency.txt")) {
            writer.write(currency);
        }catch(IOException e){
            logger.log(Level.SEVERE, errorMessage, e);
            e.printStackTrace();
        }
    }

    /**
     * Reads of activeAccount.txt to get information on what user is active.
     *
     * @return returns a List of userID, username and password
     */
    public List<String> readAccountsAndPasswords() {
        String userId;
        String username;
        String password;
        List<String> accountInfo = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(path + "activeAccount.txt"))){
            userId = reader.readLine();
            username = reader.readLine();
            password = reader.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        accountInfo.add(userId);
        accountInfo.add(username);
        accountInfo.add(password);
        return accountInfo;
    }

    public void changePassword(String string) {
        List<String> account = readAccountsAndPasswords();
        try(FileWriter writer = new FileWriter(path + "activeAccount.txt", false)) {
            writer.write(account.get(0)+"\n");
            writer.write(account.get(1)+"\n");
            writer.write(string);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
