//Corrin Hakala
//Final Project: Printing info to the CLI
//Date: Dec 6, 2026

import java.util.ArrayList;

public class CLIPrint {
    //Print the ArrayList of books 
    public static void printBooks(ArrayList<Book> books) {
        for (Book book : books) {
            System.out.printf("| %30s | %25s | %10s | %12s | %1d |\n", 
            book.title(), book.author(), book.color(), book.genre(), book.rating() );  
        }
        System.out.println(); 
    }
    //Print the index with the title
    public static void printIndexed(ArrayList<Book> books) {
        books = OrganizeBooks.sortInputOrder();
        for (int i = 0; i < books.size(); i++ ) {
            Book book = books.get(i);
            System.out.printf("| %3d | %30s |\n", i, book.title());
        }
        System.out.println(); 
    }

    public static void main(String[] args) {
        ArrayList<Book> books = FileRW.loadBooks();
        printIndexed(books);
        
    }
}
