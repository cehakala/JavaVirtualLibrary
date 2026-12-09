//Corrin Hakala
//Final Project: Main Project
//Date: Dec 6, 2026

import java.util.Scanner;
import java.util.ArrayList;

public class VirtualLibrary {
    public static void main(String[] args) {
        //Greeting
        System.out.println("Welcome!");
        
        //Open Scanner
        Scanner scanner = new Scanner(System.in);

        //Staring input
        String input = "";

        //Starting Book List
        ArrayList<Book> books = FileRW.loadBooks();
        
        //Main Loop//
        while (!input.equals("quit")) {
            System.out.print("> ");
            input = scanner.nextLine();
            input = input.toLowerCase();
            //PRINT Function//
            if (input.equals("print")) {
                CLIPrint.printBooks(books);
            }
            //SORT ALPHA TITLE Function//
            else if (input.equals("sorttitle")) {
                OrganizeBooks.sortAlphaTitle(books);
            }
            //SORT ALPHA AUTHOR Function//
            else if (input.equals("sortauthor")) {
                OrganizeBooks.sortAlphaAuthor(books);
            }  
            //SORT INT RATING Function//
            else if (input.equals("sortrating")) {
                OrganizeBooks.sortRating(books);
            } 
            //SORT INPUT ORDER Function//
            else if (input.equals("sortorder")) {
                books = OrganizeBooks.sortInputOrder();
            }
            //ADD Function//
            else if (input.equals("add")) {
                System.out.println("Please enter a title: ");
                String title = scanner.nextLine();

                System.out.println("Please enter an author: ");
                String author = scanner.nextLine();

                //Pick out of a list (BookColor.java)
                System.out.println("Please enter a color: ");
                String sColor = scanner.nextLine();
                Book.BookColor color = Book.BookColor.valueOf(sColor.toUpperCase());

                System.out.println("Please enter a genre: ");
                String genre = scanner.nextLine();
                
                //Pick out of a list (ints 0 to 5)
                System.out.println("Please enter a rating: ");
                String scannerN = scanner.nextLine();
                int rating = Integer.parseInt(scannerN);
                
                Book bk = new Book(title, author, color, genre, rating);
                ManipulateBooks.addBook(books, bk);
                FileRW.saveBooks(books);
            }
            //REMOVE Function//
            else if (input.equals("remove")) {
                CLIPrint.printIndexed(books);
                System.out.println("What numbered book would you like to remove: ");
                String scannerN = scanner.nextLine();
                int n = Integer.parseInt(scannerN);
                ManipulateBooks.removeBook(books, n);
                FileRW.saveBooks(books);
            }
             //QUIT Function//
            else if (input.equals("quit")) {
                    System.out.println("Goodbye!");
                    break;   
                }
            //BAD INPUT//
            else {
                System.out.println("Error: Did not recognize command");
                System.out.println("Please try: print, sorttitle, sortauthor, sortrating, sortorder, add, or remove");
            }
        }
    } 
}