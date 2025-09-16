// Novel.java
public class Novel {
    private int ISBN;
    private String title;
    private String author;
    private String genre;
    private double price;

    // Konstruktor kosong
    public Novel() {}

    // Konstruktor lengkap
    public Novel(int ISBN, String title, String author, String genre, double price) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
    }

    // Getter & Setter
    public int getISBN() {
        return ISBN;
    }

    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price tidak boleh negatif");
        this.price = price;
    }

    // Method display sesuai UML: menampilkan info novel ke console
    public void display() {
        System.out.println(this.toString());
    }

    @Override
public String toString() {
    return String.format(
        "Novel\n  ISBN: %d,\n  Title: %s,\n  Author: %s,\n  Genre: %s,\n  Price: %.2f",
        ISBN, title, author, genre, price
    );
    }
}

