package no.stud.ntnu.gruppe5;
import java.time.LocalDate;
import java.util.List;
import no.stud.ntnu.gruppe5.logic.CalendarActivity;
import no.stud.ntnu.gruppe5.logic.Database;
import no.stud.ntnu.gruppe5.logic.FinancialHealth;
import no.stud.ntnu.gruppe5.logic.Transaction;
import no.stud.ntnu.gruppe5.logic.TransactionList;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

 class DatabaseTest {

    Transaction transaction1 = new Transaction(LocalDate.of(2023,4,26), "test description", 100.0,
        "test category", "test sender", true);
    Transaction transaction2 = new Transaction(LocalDate.of(2022, 4, 26), "test description2", 200.0,
        "test category2", "test sender2", false);
    Transaction transaction3 = new Transaction(LocalDate.of(2021, 4, 26), "test description3", 300.0,
        "test category3", "test sender3", true);

    CalendarActivity calendarActivity1 = new CalendarActivity(LocalDate.of(2023, 4, 27),
        "test activity title", "test activity");
    CalendarActivity calendarActivity2 = new CalendarActivity(LocalDate.of(2022, 4, 27),
        "test activity title2", "test activity2");
    CalendarActivity calendarActivity3 = new CalendarActivity(LocalDate.of(2021, 4, 27),
        "test activity title3", "test activity3");

    FinancialHealth financialHealth1 = new FinancialHealth(LocalDateTime.of(
        2023, 4, 27, 13, 30), 100.0);
    FinancialHealth financialHealth2 = new FinancialHealth(LocalDateTime.of(
        2022, 4, 27, 13, 31), 200.0);
    FinancialHealth financialHealth3 = new FinancialHealth(LocalDateTime.of(
        2021, 4, 27, 13, 32), 300.0);

    Database testDatabaseTransactions = new Database("testTransactionDatabase");
    Database testDatabaseCalendarActivity = new Database("testCalendarActivityDatabase");
    Database testDatabaseFinancialHealth = new Database("testFinancialHealthDatabase");

    @Test
    void testFilename(){
        assertEquals("testTransactionDatabase.txt",testDatabaseTransactions.getFileName());
    }

    @Test
    void testDatabaseMethodsForTransactionObjects(){
        //Adds all the Transactions into the testDatabase txt file
        testDatabaseTransactions.writeObjectToFile(transaction1);
        testDatabaseTransactions.writeObjectToFile(transaction2);
        testDatabaseTransactions.writeObjectToFile(transaction3);

        //Gets the sum of all transactions in the testDatabase
        assertEquals(200.0, testDatabaseTransactions.sumAmountInDatabase());

        //Calculates the sum of the users balance
        assertEquals(200.0, testDatabaseTransactions.getSumOfBalance(testDatabaseTransactions.convertFiletoArrayListOfTransactions()));

        //Checks if the Transactions put in to the database can be returned to objects of Transaction
        TransactionList transactionList = testDatabaseTransactions.convertFiletoArrayListOfTransactions();
        assertEquals(transaction1.getDateAsString(), transactionList.getSingularTransaction(0).getDateAsString());
        assertEquals(transaction2.getAmountForDatabase(), transactionList.getSingularTransaction(1).getAmountForDatabase());
        assertEquals(transaction3.getDescription(), transactionList.getSingularTransaction(2).getDescription());

        //Replaces the current txt file with another TransactionList object
        TransactionList transactionList1 = new TransactionList();
        transactionList1.addTransactions(transaction3);
        transactionList1.addTransactions(transaction2);
        testDatabaseTransactions.replaceFile(transactionList1);
        assertEquals(transaction3.getDateAsString(), transactionList1.getSingularTransaction(0).getDateAsString());
        assertEquals(transaction2.getAmountForDatabase(), transactionList1.getSingularTransaction(1).getAmountForDatabase());

        //Deletes all Transactions in the testDatabase txt file
        testDatabaseTransactions.deleteTransaction(transaction1);
        assertEquals(2, testDatabaseTransactions.convertFiletoArrayListOfTransactions().getTransactionArrayList().size());
        testDatabaseTransactions.deleteTransaction(transaction2);
        assertEquals(1, testDatabaseTransactions.convertFiletoArrayListOfTransactions().getTransactionArrayList().size());
        testDatabaseTransactions.deleteTransaction(transaction3);
        assertEquals(0, testDatabaseTransactions.convertFiletoArrayListOfTransactions().getTransactionArrayList().size());
    }

    @Test
    void testDatabaseMethodsForActivityCalendarObjects(){
        //Adds all the activities into the testDatabase txt file
        testDatabaseCalendarActivity.writeActivityToFile(calendarActivity1);
        testDatabaseCalendarActivity.writeActivityToFile(calendarActivity2);
        testDatabaseCalendarActivity.writeActivityToFile(calendarActivity3);

        //Converts the test database to a List of CalendarActivities objects
        List<CalendarActivity> calendarActivitiesList = testDatabaseCalendarActivity.convertFiletoArrayListOfActivities();
        assertEquals(calendarActivity1.getActivity(), calendarActivitiesList.get(0).getActivity());
        assertEquals(calendarActivity2.getActivityTitle(), calendarActivitiesList.get(1).getActivityTitle());
        assertEquals(calendarActivity3.getDate(), calendarActivitiesList.get(2).getDate());

        //Deletes every single CalendarActivity objects in the database txt file
        testDatabaseCalendarActivity.deleteActivity(calendarActivity1);
        assertEquals(2, testDatabaseCalendarActivity.convertFiletoArrayListOfActivities().size());
        testDatabaseCalendarActivity.deleteActivity(calendarActivity2);
        assertEquals(1, testDatabaseCalendarActivity.convertFiletoArrayListOfActivities().size());
        testDatabaseCalendarActivity.deleteActivity(calendarActivity3);
        assertEquals(0, testDatabaseCalendarActivity.convertFiletoArrayListOfActivities().size());
    }

    @Test
    void testDatabaseMethodsForFinancialHealthObjects(){
        //Adds all FinancialHealth objects into the test database txt file
        testDatabaseFinancialHealth.writeFinancialHealthToFile(financialHealth1);
        testDatabaseFinancialHealth.writeFinancialHealthToFile(financialHealth2);
        testDatabaseFinancialHealth.writeFinancialHealthToFile(financialHealth3);

        //Reads the FinancialHealth database into a List
        assertEquals(financialHealth1.getValue(), testDatabaseFinancialHealth.readFinancialHealthFromFile().get(0).getValue());
        assertEquals(financialHealth2.getDate(), testDatabaseFinancialHealth.readFinancialHealthFromFile().get(1).getDate());
        assertEquals(financialHealth3.getDate(), testDatabaseFinancialHealth.readFinancialHealthFromFile().get(2).getDate());
    }
}
