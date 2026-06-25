package librarynet;
import librarynet.db.BookDAO;
public class TestDB {

    public static void main(String[] args) {

        BookDAO dao = new BookDAO();

        dao.addBook(
            "Java Programming",
            "James Gosling",
            "Programming",
            true
        );
        dao.addBook("Data Structures", "Mark Allen Weiss", "Computer Science", true);

        dao.addBook("Operating Systems", "Galvin", "CS", true);

    }
}