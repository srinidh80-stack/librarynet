package librarynet.db;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookDAO {

    public void addBook(String title, String author, String category, boolean available) {

        String sql = "INSERT INTO books(title,author,category,available) VALUES(?,?,?,?)";

        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setBoolean(4, available);

            ps.executeUpdate();

            System.out.println("Book Added Successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}