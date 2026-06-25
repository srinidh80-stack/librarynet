package librarynet.service;
import librarynet.db.BookDAO;
import librarynet.db.MembersDAO;
import librarynet.db.BorrowRecordDAO;
import librarynet.CSVLogger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import librarynet.model.Book;
import librarynet.model.Member;
import librarynet.trees.AVLCatalog;
import librarynet.trees.BSTCatalog;
import librarynet.trees.BTreeIndex;
public class LibraryManager {
    private final Map<Integer, Book> books = new LinkedHashMap<>();
    private final Map<Integer, Member> members = new LinkedHashMap<>();
    private final Map<Integer, Integer> availableCopies = new LinkedHashMap<>();
    private final List<BorrowRecord> borrowRecords = new ArrayList<>();
    private int nextRecordId = 1;

    private final BSTCatalog bstCatalog = new BSTCatalog();
    private final AVLCatalog avlCatalog = new AVLCatalog();
    private final BTreeIndex bTreeIndex = new BTreeIndex();

    public void addBook(Book book, int copies) {

        books.put(book.id, book);
        availableCopies.put(book.id, Math.max(0, copies));
        bstCatalog.insert(book);
        avlCatalog.insert(book);
        bTreeIndex.insert(book);

        BookDAO dao = new BookDAO();
        dao.addBook(book.title, book.author, book.category, true);

        CSVLogger.log("ADD_BOOK", book.title);
    }

    public void addMember(Member member) {

        members.put(member.id, member);

        MembersDAO dao = new MembersDAO();
        dao.addMember(member.name, member.name.toLowerCase().replace(" ","")+"@gmail.com");

        CSVLogger.log("ADD_MEMBER", member.name);
    }

    public List<Book> getBooksSortedById() {
        return bstCatalog.inOrder();
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members.values());
    }

    public Book searchById(int id) {
        return avlCatalog.search(id);
    }

    public List<Book> searchByTitle(String titlePart) {
        String key = titlePart.toLowerCase();
        List<Book> result = new ArrayList<>();

        for (Book book : books.values()) {
            if (book.title.toLowerCase().contains(key)) {
                result.add(book);
            }
        }

        result.sort(Comparator.comparingInt(book -> book.id));
        return result;
    }

    public List<Book> rangeByYear(int startYear, int endYear) {
        return bTreeIndex.rangeByYear(startYear, endYear);
    }

    public BorrowRecord borrowBook(int memberId, int bookId) {

        Member member = members.get(memberId);
        Book book = books.get(bookId);

        if (member == null || book == null) {
            return null;
        }

        int copies = availableCopies.getOrDefault(bookId, 0);

        if (copies <= 0) {
            return null;
        }

        availableCopies.put(bookId, copies - 1);

        BorrowRecord record =
                new BorrowRecord(
                        nextRecordId++,
                        member,
                        book,
                        LocalDate.now());

        borrowRecords.add(record);
        BorrowRecordDAO dao = new BorrowRecordDAO();
        dao.borrowBook(book.id, member.id);

        CSVLogger.log(
                "BORROW_BOOK",
                member.name + "-" + book.title);

        return record;
    }

    public boolean returnBook(int recordId) {

        for (BorrowRecord record : borrowRecords) {

            if (record.recordId == recordId && record.isActive()) {

                record.markReturned(LocalDate.now());

                availableCopies.put(
                        record.book.id,
                        availableCopies.getOrDefault(record.book.id, 0) + 1);

                CSVLogger.log(
                        "RETURN_BOOK",
                        record.member.name + "-" + record.book.title);

                return true;
            }
        }

        return false;
    }

    public int availableCopies(int bookId) {
        return availableCopies.getOrDefault(bookId, 0);
    }

    public List<BorrowRecord> getBorrowRecords() {
        return new ArrayList<>(borrowRecords);
    }

    public List<BorrowRecord> getActiveBorrowRecords() {

        List<BorrowRecord> active = new ArrayList<>();

        for (BorrowRecord record : borrowRecords) {
            if (record.isActive()) {
                active.add(record);
            }
        }

        return active;
    }

    public boolean hasBooks() {
        return !books.isEmpty();
    }

    public boolean hasMembers() {
        return !members.isEmpty();
    }
}