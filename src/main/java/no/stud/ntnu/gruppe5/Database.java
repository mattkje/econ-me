package no.stud.ntnu.gruppe5;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 *  This class contains all necessary commands to read and write from text files
 *  The user saves data on these text files and these methods make it easier for the rest of the code to function
 *
 *
 */
public class Database {

    // The filename without .txt
    private String fileName;

    /**
     *  Constructor of an instance of a Database.
     *
     * @param fileName contains filename + txt to ensure the file is correct
     */
    public  Database(String fileName){
        this.fileName = fileName + ".txt";
    }

    /**
     * Allows for adding strings to the database file.
     *
     * @param text, text to be submitted
     */
    public void writeToFile(String text){
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(this.getFileName()));
            writer.write(text);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();;
        }
    }
    
    /**
     *  Returns filename
     * @return filename as string
     */
    public String getFileName(){
        return this.fileName;
    }


}
