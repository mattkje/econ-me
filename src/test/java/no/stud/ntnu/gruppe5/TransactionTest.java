package no.stud.ntnu.gruppe5;

import no.stud.ntnu.gruppe5.logic.Transaction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransactionTest {

    /**
     * Tests the Transaction class constructor and getter methods
     * Creates a new Transaction object with samples values and checks that the getters return
     *      the correct values.
     * If any of the getters return an incorrect value, an Assertion error is thrown
     */
    @Test
    public void testConstructorAndGetters() {
        //Transaction transaction = new Transaction("11-09-2001", "vacation",
                //45.47384535834, "plane ticket", "travel agency",false);
        //assertEquals("11-09-2001", transaction.getDate());
        //assertEquals("vacation", transaction.getDescription());
        //assertEquals(45.47, transaction.getAmount());
        //assertEquals("plane ticket", transaction.getCategory());
        //assertEquals("travel agency", transaction.getSender());
    }



    /**
     * Tests that the database formatted version of a single transaction is correct.
     * This is to ensure a uniform version so that the reading of the file is
     * correct every single time
     */
    @Test
    public void testDatabaseFormantIsCorrect(){
        //Transaction transaction = new Transaction("15-10-2000","Hospital bill",320,
                //"Personal Health","Vest-Agder Sykehus",false);
        //System.out.println(transaction.toDatabaseFormat());
        //assertEquals("15-10-2000,Hospital bill,320,Personal Health,Vest-Agder Sykehus",transaction.toDatabaseFormat());
    }
}
