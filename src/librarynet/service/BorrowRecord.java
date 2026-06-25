package librarynet.service;

import java.time.LocalDate;

import librarynet.model.Book;
import librarynet.model.Member;

public class BorrowRecord {
    public final int recordId;
    public final Member member;
    public final Book book;
    public final LocalDate borrowDate;
    public LocalDate returnDate;

    public BorrowRecord(int recordId, Member member, Book book, LocalDate borrowDate) {
        this.recordId = recordId;
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
    }

    public boolean isActive() {
        return returnDate == null;
    }

    public void markReturned(LocalDate date) {
        returnDate = date;
    }

    @Override
    public String toString() {
        String status = isActive() ? "BORROWED" : "RETURNED on " + returnDate;
        return "RecordID=" + recordId
                + " | Member=" + member.id + "-" + member.name
                + " | Book=" + book.id + "-" + book.title
                + " | BorrowDate=" + borrowDate
                + " | Status=" + status;
    }
}
