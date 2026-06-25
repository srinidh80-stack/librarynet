package librarynet.trees;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import librarynet.model.Book;

public class BTreeIndex {
    private final List<Book> records = new ArrayList<>();

    public void insert(Book book) {
        records.add(book);
        records.sort(Comparator.comparingInt(b -> b.id));
    }

    public Book searchById(int id) {
        int low = 0;
        int high = records.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (records.get(mid).id == id) {
                return records.get(mid);
            }
            if (id < records.get(mid).id) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return null;
    }

    public List<Book> rangeByYear(int startYear, int endYear) {
        List<Book> result = new ArrayList<>();
        for (Book book : records) {
            if (book.year >= startYear && book.year <= endYear) {
                result.add(book);
            }
        }
        result.sort(Comparator.comparingInt(b -> b.year));
        return result;
    }

    public String databaseIndexingUse() {
        return "B-Tree keeps large disk/database indexes shallow for fast search, insertion, and deletion.";
    }
}
