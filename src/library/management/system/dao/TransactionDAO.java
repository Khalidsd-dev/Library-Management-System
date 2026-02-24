/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.management.system.dao;

import library.management.system.DBConnection;
import java.sql.*;

/**
 *
 * @author Shadrack
 */
public class TransactionDAO {
    
    public void borrowBook(int userId, int bookId) {

        String check = "SELECT available_copies FROM Books WHERE book_id = ?";
        String insert = "INSERT INTO Transactions (borrow_date, status, user_id, book_id) VALUES (CURDATE(), 'BORROWED', ?, ?)";
        String update = "UPDATE Books SET available_copies = available_copies - 1 WHERE book_id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            PreparedStatement checkStmt = conn.prepareStatement(check);
            checkStmt.setInt(1, bookId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next() && rs.getInt("available_copies") > 0) {

                PreparedStatement insertStmt = conn.prepareStatement(insert);
                insertStmt.setInt(1, userId);
                insertStmt.setInt(2, bookId);
                insertStmt.executeUpdate();

                PreparedStatement updateStmt = conn.prepareStatement(update);
                updateStmt.setInt(1, bookId);
                updateStmt.executeUpdate();

                conn.commit();
                System.out.println("Book borrowed successfully!");

            } else {
                conn.rollback();
                System.out.println("Book not available.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int transactionId, int bookId) {

        String updateTransaction = "UPDATE Transactions SET return_date = CURDATE(), status = 'RETURNED' WHERE transaction_id = ?";
        String updateBook = "UPDATE Books SET available_copies = available_copies + 1 WHERE book_id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            PreparedStatement stmt1 = conn.prepareStatement(updateTransaction);
            stmt1.setInt(1, transactionId);
            stmt1.executeUpdate();

            PreparedStatement stmt2 = conn.prepareStatement(updateBook);
            stmt2.setInt(1, bookId);
            stmt2.executeUpdate();

            conn.commit();
            System.out.println("Book returned successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
