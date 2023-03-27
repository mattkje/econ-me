package no.stud.ntnu.gruppe5.logic;

import java.time.ZonedDateTime;

/**
 *  Represents a calendar activity to be placed in a calendar.
 */
public class CalendarActivity {
    private ZonedDateTime date;
    private String clientName; // change to userName(?)
    private Integer serviceNo; // ???

    // TODO: Fiks parameterene så de passer vår kode
    /**
     *  Constructor for a single calendarActivity .
     *
     * @param date Time of activity
     * @param clientName Name of activity
     * @param serviceNo Unknown
     */
    public CalendarActivity(ZonedDateTime date, String clientName, Integer serviceNo) {
        this.date = date;
        this.clientName = clientName;
        this.serviceNo = serviceNo;
    }

    public ZonedDateTime getDate() {
        return date;
    }

    public void setDate(ZonedDateTime date) {
        this.date = date;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public Integer getServiceNo() {
        return serviceNo;
    }

    public void setServiceNo(Integer serviceNo) {
        this.serviceNo = serviceNo;
    }

    @Override
    public String toString() {
        return "CalenderActivity{"
            + "date=" + date
            + ", clientName='" + clientName + '\''
            + ", serviceNo=" + serviceNo
            + '}';
    }
}