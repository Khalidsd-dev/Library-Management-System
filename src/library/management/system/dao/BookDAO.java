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

        boolean hasBook = false;
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql);
                ) {
            
            System.out.println("Book_Id  |   Book_Title    |   Available_Copies     |");
                while (rs.next()) {
                    hasBook = true;
                    
                System.out.println(
                        rs.getInt("book_id") + " | " +
                        rs.getString("title") + " | Available: " +
                        rs.getInt("available_copies")
                );
            }
                if (!hasBook) {
                System.out.println("No books Available in Library!");
            }
            }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed t get Books.");
        }
    }
    
    public void updateBook(int bookId, String newTitle, String newIsbn, int newTotalCopies) {

    String sql = "UPDATE Books SET title = ?, isbn = ?, total_copies = ?, available_copies = ? WHERE book_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, newTitle);
        stmt.setString(2, newIsbn);
        stmt.setInt(3, newTotalCopies);
        stmt.setInt(4, newTotalCopies); // Reset available copies
        stmt.setInt(5, bookId);

        int rows = stmt.executeUpdate();

        if (rows > 0)
            System.out.println("Book updated successfully!");
        else
            System.out.println("Book not found.");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    public void deleteBook(int bookId) {

    String sql = "DELETE FROM Books WHERE book_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, bookId);

        int rows = stmt.executeUpdate();

        if (rows > 0)
            System.out.println("Book deleted successfully!");
        else
            System.out.println("Book not found.");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
