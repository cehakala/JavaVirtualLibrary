//Corrin Hakala
//Final Project: Book Record

public record Book(String title, String author, BookColor color, String genre, int rating) 
{
    public enum BookColor {
        RED, ORANGE, YELLOW, GREEN, TEAL, BLUE, PURPLE, PINK
    }

    public Book {
        if (rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 0 and 5.");
        }
    }
}
