package no.stud.ntnu.gruppe5;

public class Main2 {
    public static void main(String[] args) {
        Database database = new Database("commerceExpenses");
        Transaction transaction = new Transaction("10-10-2020","Ting",300,"Mat","Rema 1000",false);
        database.writeObjectToFile(transaction);
    }


}