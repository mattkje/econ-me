package no.stud.ntnu.gruppe5.logic;

import java.time.LocalDate;
import java.time.ZonedDateTime;

/**
 *  Represents a calendar activity to be placed in a calendar.
 */
public class CalendarActivity {
    private LocalDate date;

    private String activityTitle;
    private String activity; // change to userName(?)

    // TODO: Fiks parameterene så de passer vår kode
    /**
     *  Constructor for a single calendarActivity .
     *
     * @param date Time of activity
     * @param activity Name of activity
     */
    public CalendarActivity(LocalDate date, String activityTitle, String activity) {
        this.date = date;
        this.activityTitle = activityTitle;
        this.activity = activity;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getActivity() {
        return activity;
    }

    public String getActivityTitle(){
        return activityTitle;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }


    @Override
    public String toString() {
        return "CalenderActivity{"
            + "date=" + date
            + ", activity='" + activity + '\''
            + '}';
    }
}