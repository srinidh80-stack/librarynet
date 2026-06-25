package librarynet.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;
import java.time.LocalDate;

public class BorrowRecordDAO {

    public void borrowBook(int bookId, int memberId) {

        String sql = "INSERT INTO borrow_records(book_id, member_id, borrow_date) VALUES (?, ?, ?)";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, bookId);
            ps.setInt(2, memberId);
            ps.setDate(3, Date.valueOf(LocalDate.now()));

            ps.executeUpdate();

            System.out.println("Borrow Record Added Successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}