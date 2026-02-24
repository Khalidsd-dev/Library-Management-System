/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.management.system.dao;
import java.sql.*;
import library.management.system.DBConnection;
import library.management.system.model.Book;
/**
 *
 * @author Shadrack
 */
public class BookDAO {
    
    public void addBook(Book book) {

        String sql = "INSERT INTO Books (title, isbn, total_copies, available_copies) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getIsbn());
            stmt.setInt(3, book.getTotalCopies());
            stmt.setInt(4, book.getTotalCopies());

            stmt.executeUpdate();
            System.out.println("Book added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {

        String sql = "SELECT * FROM Books";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("book_id") + " | " +
                        rs.getString("title") + " | Available: " +
                        rs.getInt("available_copies")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
