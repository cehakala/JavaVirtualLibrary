//Corrin Hakala
//Final Project: CSV File Reader

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.awt.Color;

public class FileReader {
    public static void main(String[] args) {    

        File file = new File("BookList.csv");
        try (Scanner scanner = new Scanner(file)) {
            String heading = scanner.nextLine(); // Ignore first line

            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();

                String[] parts = line.split(","); // split the line on commas
                if (parts.length < 5) continue;

                String title = parts[0];
                String author = parts[1];
                String color = parts[2];
                String genre =  parts[3];
                int rating = Integer.parseInt(parts[4]);

                Book bk(title, author, color, genre, rating);
                

                //System.out.printf("| %30s | %25s | %10s | %12s | %1d |\n", title, author, color, genre, rating);
            }

        } 
        catch (FileNotFoundException e) {
            System.err.println("File " + file + " does not exist");
            return;
        }
    }    
}