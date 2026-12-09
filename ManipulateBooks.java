//Corrin Hakala
//Final Project: Adds and removes books from the list
//Date: Dec 6, 2026

import java.util.ArrayList;

public class ManipulateBooks {
    //Add a book
    public static void addBook(ArrayList<Book> books, Book book) {
        books.add(book);
    }

    //Remove a book 
    public static void removeBook(ArrayList<Book> books, int n) {
        if (n >= 0 && n < books.size()) {
            books.remove(n);
        }
        else {
            System.out.println("Invalid book number.");
        }
    }
    
}
