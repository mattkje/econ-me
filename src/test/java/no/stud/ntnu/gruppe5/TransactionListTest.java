package no.stud.ntnu.gruppe5;

import no.stud.ntnu.gruppe5.logic.Transaction;
import no.stud.ntnu.gruppe5.logic.TransactionList;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransactionListTest {

    @Test
    public void testIfItemIsAddedToArray() {
        ArrayList<Transaction> transactionArrayList =  new ArrayList<Transaction>();
        //Transaction transaction = new Transaction("15.03.2023", "Groceries", 200, "Food",
                //"Adrian Johansen",false);
        //transactionArrayList.add(transaction);
        //assertEquals(1,transactionArrayList.size());
    }

    @Test
    public void testGetTransactionList(){
        TransactionList transactionList = new TransactionList();
        //Transaction transaction = new Transaction("15.03.2023", "Cool glasses", 200, "Dirty",
                //"Adrian Johansen",false);
        //Transaction transaction2 = new Transaction("16.03.2023", "Burger", 4000,
                //"Stinky", "Arne",false);
        //transactionList.addTransactions(transaction);
        //transactionList.addTransactions(transaction2);
        System.out.println(transactionList.getAllTransactionList());
    }

    @Test
    public void testGetTransactionByDate(){
        TransactionList transactionList = new TransactionList();
        //Transaction transaction = new Transaction("15.03.2023", "Cool glasses", 200, "Dirty",
                //"Adrian Johansen",false);
        //Transaction transaction2 = new Transaction("15.03.2023", "Burger", 4000,
                //"Stinky", "Arne",false);
        //Transaction transaction3 = new Transaction("16.03.2023", "Burger", 4000,
                //"Stinky", "Arne",false);
        //transactionList.addTransactions(transaction);
        //transactionList.addTransactions(transaction2);
        //System.out.println(transactionList.getTransactionsByDate("15.03.2023"));
    }

    @Test
    public void testGetTransactionBySpecifiedArea(){
        TransactionList transactionList = new TransactionList();
        //Transaction transaction = new Transaction("15.03.2023", "Cool glasses", 200, "Dirty",
                //"Adrian Johansen",false);
        //Transaction transaction2 = new Transaction("15.03.2023", "Burger", 4000,
                //"Stinky", "Arne",false);
        //Transaction transaction3 = new Transaction("16.03.2023", "Burger", 4000,
                //"Stinky", "Arne",false);
        //transactionList.addTransactions(transaction);
        //transactionList.addTransactions(transaction2);
        //transactionList.addTransactions(transaction3);
        //assertEquals(transactionList.getTransactionArrayList(),transactionList.getTransactionsInSpecificArea(1,5));
    }
}
