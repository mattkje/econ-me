package no.stud.ntnu.gruppe5.logic;

/**
 * Class representing account balance for a random given account
 * Contains date of balance and balance as double
 */

public class Balance {
    // DD - MM - YYYY
    private String date;
    // Balance as double
    private double balance;

    /**
     * Construcor for a single instance of balance
     * @param date - DD - MM - YYYY
     * @param balance as double
     */
    public Balance(String date, double balance){
        this.date = date;
        this.balance = balance;
    }

    public String getDate(){
        return this.date;
    }
    public double getBalance(){
        return this.balance;
    }

    /**
     * Converts object to a database friendly format - "," as splitter between parameters in object
     * Inverse conversion is done by the Database object
     * @return object as string with comma seperator
     */
    public String toDatabaseFormat(){
        return this.getDate() + "," + this.getBalance();
    }
}
