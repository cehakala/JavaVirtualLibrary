//Corrin Hakala
//Final Project: CSV File Reader
//Date: Dec 6, 2026

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;


public class FileRW {
    //Load the file BookList.csv
    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        File file = new File("BookList.csv");

        try (Scanner scanner = new Scanner(file)) {
            String heading = scanner.nextLine();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                String[] parts = line.split(",");
                if (parts.length < 5) continue;

                String title = parts[0];
                String author = parts[1];
                String sColor = parts[2];
                Book.BookColor color = Book.BookColor.valueOf(sColor.toUpperCase());
                String genre = parts[3];
                int rating = Integer.parseInt(parts[4]);

                Book bk = new Book(title, author, color, genre, rating);
                books.add(bk);
            }
        }
        catch (FileNotFoundException e) {
            System.err.println("File " + file + " does not exist");
        }
        return books;
    }

    //Save books to BookList.csv
    public static void saveBooks(ArrayList<Book> books) {
        File file = new File("BookList.csv");
        try (PrintWriter writer = new PrintWriter(file)) {
            writer.write("Title,Author,Color,Genre,Rating\n");
            for (Book book : books) {
                writer.write(book.title() + "," + book.author() + "," + book.color() + "," + 
                book.genre() + "," + book.rating() + "\n");
            }
        }
        catch (IOException e) {
            System.out.println("Error saving file.");
        } 
    }

    public static void main(String[] args) {
        ArrayList<Book> books = loadBooks();
        System.out.println(books.size());
    }
}