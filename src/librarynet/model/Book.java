package librarynet.model;

public class Book {
    public final int id;
    public final String title;
    public final String author;
    public final String category;
    public final int year;
    public final int popularity;
    public final int borrowCount;

    public Book(int id, String title, String author, String category, int year, int popularity, int borrowCount) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.year = year;
        this.popularity = popularity;
        this.borrowCount = borrowCount;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author + " | " + category + " | " + year
                + " | popularity=" + popularity + " | borrowed=" + borrowCount;
    }
}
