package no.stud.ntnu.gruppe5;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class DatabaseTest {

    @Test
    public void testFilename(){
        Database database = new Database("testDatabase");
        assertEquals("testDatabase.txt",database.getFileName());
    }
}
