package librarynet.trees;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import librarynet.model.Book;

public class BPlusTreeIndex {
    private final List<Book> leafChain = new ArrayList<>();

    public void insert(Book book) {
        leafChain.add(book);
        leafChain.sort(Comparator.comparingInt(b -> b.year));
    }

    public List<Book> rangeQueryByYear(int startYear, int endYear) {
        List<Book> result = new ArrayList<>();
        for (Book book : leafChain) {
            if (book.year >= startYear && book.year <= endYear) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> rangeQueryByCategory(String category) {
        List<Book> result = new ArrayList<>();
        for (Book book : leafChain) {
            if (book.category.equalsIgnoreCase(category)) {
                result.add(book);
            }
        }
        return result;
    }

    public String concept() {
        return "B+ Tree stores records in linked leaves, making range scans faster than ordinary B-Tree scans.";
    }
}
