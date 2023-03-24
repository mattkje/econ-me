package no.stud.ntnu.gruppe5;

import no.stud.ntnu.gruppe5.logic.Database;
import no.stud.ntnu.gruppe5.logic.Transaction;

import java.time.LocalDate;

public class Main2 {

    public static void main( String[] args){
        Database database = new Database("personalTransactions");
        Transaction transaction = new Transaction(LocalDate.of(2002,02,02),"Ting",200,"Tang","Ole",false);
        database.writeObjectToFile(transaction);
        System.out.println(transaction.getDateAsString());
    }
}
