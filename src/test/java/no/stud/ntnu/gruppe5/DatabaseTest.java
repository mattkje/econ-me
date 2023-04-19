package no.stud.ntnu.gruppe5;
import no.stud.ntnu.gruppe5.logic.Database;
import no.stud.ntnu.gruppe5.logic.FinancialHealth;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;


public class DatabaseTest {

    @Test
    public void testFilename(){
        Database database = new Database("testDatabase");
        assertEquals("testDatabase.txt",database.getFileName());
    }

    @Test
    public void convertFiletoArrayListOfTransactions(){
        Database database = new Database("testDatabase");

        System.out.println(database.convertFiletoArrayListOfTransactions().getAllTransactionList());
    }

    @Test
    public void sumAllAmountsInDatabase(){
        Database database = new Database("testDatabase");
        System.out.println(database.sumAmountInDatabase());
    }

    @Test
    public void sumCustomMonthInDatabase(){
        Database database = new Database("testDatabase");
        //System.out.println(database.sumAmountByCustomMonth("01.02.2023"));
    }

    @Test
    public void testFinancialHealth(){
        Database database = new Database("financialHealth");
        FinancialHealth financialHealth = new FinancialHealth(LocalDateTime.now(), 10000);
        database.writeFinancialHealthToFile(financialHealth);
    }
}
