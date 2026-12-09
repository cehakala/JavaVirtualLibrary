//Corrin Hakala
//Final Project: Organize the list of books in different ways
//Date: Dec 6, 2026

import java.util.ArrayList;

public class OrganizeBooks {
    //Sort Input Order
    public static ArrayList<Book> sortInputOrder() {
        ArrayList<Book> books = FileRW.loadBooks();
        return books;
    }

    //Sort Alphabetically by Title
    public static void sortAlphaTitle(ArrayList<Book> books) {
        for (int i = 0; i < books.size() - 1; i++) {
            for (int j = i + 1; j < books.size(); j++) {
                if (books.get(i).title().compareTo(books.get(j).title()) > 0) {
                    Book temp = books.get(i);
                    books.set(i, books.get(j));
                    books.set(j, temp);
                }
            }
        }
    }

    //Sort Alphabetically by Author
    public static void sortAlphaAuthor(ArrayList<Book> books) {
        for (int i = 0; i < books.size() - 1; i++) {
            for (int j = i + 1; j < books.size(); j++) {
                if (books.get(i).author().compareTo(books.get(j).author()) > 0) {
                    Book temp = books.get(i);
                    books.set(i, books.get(j));
                    books.set(j, temp);
                }
            }
        }
    }

    //Sort by Rating (5 to 0)
    public static void sortRating(ArrayList<Book> books) {
        for (int i = 0; i < books.size() - 1; i++) {
            for (int j = i + 1; j < books.size(); j++) {
                if (books.get(i).rating() < books.get(j).rating()) {
                    Book temp = books.get(i);
                    books.set(i, books.get(j));
                    books.set(j, temp);
                }
            }
        }
    }   

    public static void main(String[] args) {
        ArrayList<Book> books = FileRW.loadBooks();
        sortAlphaTitle(books);
        CLIPrint.printBooks(books);
        sortAlphaAuthor(books);
        CLIPrint.printBooks(books);
        sortRating(books);
        CLIPrint.printBooks(books);
        books = sortInputOrder();
        CLIPrint.printBooks(books);   
    }
}