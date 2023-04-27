package no.stud.ntnu.gruppe5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import no.stud.ntnu.gruppe5.logic.CalendarActivity;
import org.junit.jupiter.api.Test;

class CalendarActivityTest {
  CalendarActivity calendarActivity = new CalendarActivity(LocalDate.of
      (2023, 4, 27), "test activity title", "test activity");

  @Test
  void testGetMethodsOfCalendarActivity(){
    assertEquals("test activity", calendarActivity.getActivity());
    assertEquals("test activity title", calendarActivity.getActivityTitle());
    assertEquals(LocalDate.of(2023, 4, 27), calendarActivity.getDate());
  }

  @Test
  void testToStringMethod(){
    assertEquals("CalenderActivity{date=2023-04-27, activity='test activity'}",
        calendarActivity.toString());
  }
}
