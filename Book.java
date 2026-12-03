//Corrin Hakala
//Final Project: Book Class
//Note: turn this into a record

import java.awt.Color;

public class Book {
    private final String title;
    private final String author;
    private final Color color;
    private final String genre;
    private final int rating;

    public Book(String bkTitle, String bkAuthor, Color bkColor, String bkGenre, int bkRating) {
        title = bkTitle;
        author = bkAuthor;
        color = bkColor;
        genre = bkGenre;
        rating = bkRating;
    }

    public String title() {
        return title;
    }

    public String author() {
        return author;
    }

    public Color color() {
        return color;
    }

    public String genre() {
        return genre;
    }

    public int rating() {
        return rating;
    }

}
