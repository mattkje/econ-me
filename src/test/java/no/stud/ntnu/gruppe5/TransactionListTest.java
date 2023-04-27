package no.stud.ntnu.gruppe5;

import no.stud.ntnu.gruppe5.logic.Transaction;
import no.stud.ntnu.gruppe5.logic.TransactionList;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionListTest {
    Transaction transaction1 = new Transaction(LocalDate.of(2023,4,26), "test description", 100.0,
        "test category", "test sender", true);
    Transaction transaction2 = new Transaction(LocalDate.of(2022, 4, 26), "test description2", 200.0,
        "test category2", "test sender2", false);
    Transaction transaction3 = new Transaction(LocalDate.of(2021, 4, 26), "test description3", 300.0,
        "test category3", "test sender3", true);

    @Test
    void testGetAllTransactionListAndToStringFr() {
        TransactionList transactionList = new TransactionList();
        transactionList.addTransactions(transaction1);
        transactionList.addTransactions(transaction2);
        transactionList.addTransactions(transaction3);
        assertEquals(List.of(transaction1, transaction2, transaction3), transactionList.getTransactionArrayList());
        assertEquals("2023-04-26, 100.0, test sender, test description, test category, true\n" +
                "2023-04-26, -200.0, test sender2, test description2, test category2, false\n" +
                "2023-04-26, 300.0, test sender3, test description3, test category3, true\n",
            transactionList.getAllTransactionList());
        assertEquals("2023-04-26, 100.0, test sender, test description, test category, true",
            transactionList.toStringFr(transaction1));
    }

    @Test
    void testGetSingularTransactionFromTransactionList(){
        TransactionList transactionList = new TransactionList();
        transactionList.addTransactions(transaction1);
        transactionList.addTransactions(transaction2);
        transactionList.addTransactions(transaction3);
        assertEquals(transaction1, transactionList.getSingularTransaction(0));
        assertEquals(transaction2, transactionList.getSingularTransaction(1));
        assertEquals(transaction3, transactionList.getSingularTransaction(2));
    }

    @Test
    void testGetTransactionsIncomeAndTransactionsExpenses(){
        TransactionList transactionList = new TransactionList();
        transactionList.addTransactions(transaction1);
        transactionList.addTransactions(transaction2);
        transactionList.addTransactions(transaction3);
        assertEquals(List.of(transaction1, transaction3), transactionList.getTransactionsIncome());
        assertEquals(List.of(transaction2), transactionList.getTransactionsExpenses());
    }

    @Test
    void testGetTransactionByMonth(){
        TransactionList transactionList = new TransactionList();
        transactionList.addTransactions(transaction1);
        transactionList.addTransactions(transaction2);
        transactionList.addTransactions(transaction3);
        assertEquals(List.of(transaction2), transactionList.getTransactionsByMonth(4, 2022));
        assertEquals(List.of(transaction3), transactionList.getTransactionsByMonth(4, 2021));
        assertEquals(List.of(), transactionList.getTransactionsByMonth(3, 2022));
    }

    /**
     * Here the only Transaction object that matters is transaction1, since the getExpenseByCategory and
     * getIncomesByCategory checks a list of the last month.
     * This test will only pass throughout the month of April in 2023.
     */
    @Test
    void testGetExpensesAndIncomeByCategory(){
        TransactionList transactionList = new TransactionList();
        transactionList.addTransactions(transaction1);
        transactionList.addTransactions(transaction2);
        transactionList.addTransactions(transaction3);
        assertEquals(List.of(-0.0,-0.0,-0.0,-0.0,-0.0,-0.0,-0.0,-0.0,-0.0,-0.0), transactionList.getExpensesByCategory());
        assertEquals(List.of(0.0, 0.0, 100.0), transactionList.getIncomesByCategory());
    }

    /**
     * This test will only pass throughout the month of April in 2023.
     */
    @Test
    void testGetLastMonthExpensesAndIncome(){
        TransactionList transactionList = new TransactionList();
        transactionList.addTransactions(transaction1);
        transactionList.addTransactions(transaction2);
        transactionList.addTransactions(transaction3);
        assertEquals(List.of(transaction1), transactionList.getLastMonthExpensesAndIncome());
    }
}