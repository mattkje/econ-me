package no.stud.ntnu.gruppe5;

import no.stud.ntnu.gruppe5.logic.Transaction;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {
    @Test
    void testGetMethodsInTransaction(){
        Transaction transaction = new Transaction(LocalDate.now(), "test description", 100.0,
            "test category", "test sender", true);
        assertEquals(LocalDate.now(), transaction.getDate());
        assertEquals("test description", transaction.getDescription());
        assertEquals(100.0, transaction.getAmount());
        assertEquals(100.0, transaction.getAmountForDatabase());
        assertEquals("test category", transaction.getCategory());
        assertEquals("test sender", transaction.getSender());
        assertTrue(transaction.getIsIncome());
    }

    @Test
    void testTransactionIsIncomeFalse(){
        Transaction transaction = new Transaction(LocalDate.now(), "test description", 100.0,
            "test category", "test sender", false);
        assertEquals(LocalDate.now(), transaction.getDate());
        assertEquals("test description", transaction.getDescription());
        assertEquals(100.0, transaction.getAmountForDatabase());
        assertEquals(-100.0, transaction.getAmount());
        assertEquals("test category", transaction.getCategory());
        assertEquals("test sender", transaction.getSender());
        assertFalse(transaction.getIsIncome());
    }

    @Test
    void testTransactionToDatabaseFormat(){
        Transaction transaction = new Transaction(LocalDate.now(), "test description", 100.0,
            "test category", "test sender", false);
        assertEquals(LocalDate.now() + ",test description,100.0,test category,test sender,false",
            transaction.toDatabaseFormat());
    }
}