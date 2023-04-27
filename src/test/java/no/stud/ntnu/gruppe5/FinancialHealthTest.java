package no.stud.ntnu.gruppe5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.time.LocalDateTime;
import no.stud.ntnu.gruppe5.logic.FinancialHealth;
import org.junit.jupiter.api.Test;

class FinancialHealthTest {
  FinancialHealth financialHealth = new FinancialHealth(LocalDateTime.of(2023, 4, 27, 10, 42), 100.0);

  @Test
  void testGetMethodsOfFinancialHealth(){
    assertEquals("27.04.2023 10:42", financialHealth.getDate());
    assertEquals(100.0, financialHealth.getValue());
  }

  @Test
  void testToDatabaseFormatAndFromDatabaseFormat(){
    String databaseFormat = financialHealth.toDatabaseFormat();
    FinancialHealth financialHealth1 = FinancialHealth.fromDatabaseFormat(databaseFormat);
    assertEquals(financialHealth1.getDate(), financialHealth.getDate());
    assertEquals(financialHealth1.getValue(), financialHealth.getValue());
  }
}
