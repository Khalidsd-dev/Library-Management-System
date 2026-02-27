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
    
    

    // borrow Books only if we have copies available 
    public void borrowBook(int userId, int bookId) {
      
        String check = "SELECT * FROM Books WHERE book_id = ?";
        String insert = "INSERT INTO Transactions (borrow_date, status, user_id, book_id) VALUES (CURDATE(), 'BORROWED', ?, ?)";
        String update = "UPDATE Books SET available_copies = available_copies - 1 WHERE book_id = ?";

        try (Connection conn = DBConnection.getConnection()){

            conn.setAutoCommit(false);

            PreparedStatement checkStmt = conn.prepareStatement(check);
            checkStmt.setInt(1, bookId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next() && rs.getInt("available_copies") > 0) {

                // Get totalCopies from DB
                int available = rs.getInt("available_copies");
                
                if(available > 0) {
                    PreparedStatement insertStmt = conn.prepareStatement(insert);
                insertStmt.setInt(1, userId);
                insertStmt.setInt(2, bookId);
                insertStmt.executeUpdate();

                PreparedStatement updateStmt = conn.prepareStatement(update);
                updateStmt.setInt(1, bookId);
                updateStmt.executeUpdate();
                
                

                conn.commit();
                System.out.println("Book borrowed successfully!");
                System.out.println("Remaining copies: " + (available - 1));


                }
                
            } else {
                conn.rollback();
                System.out.println("No copies available!");
            }
            
           

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    // Return book only if they where borrowed
  public void returnBook(int userId, int bookId) {

    String findTransaction = 
        "SELECT transaction_id FROM Transactions " +
        "WHERE user_id = ? AND book_id = ? AND status = 'BORROWED' LIMIT 1";

    String updateTransaction = 
        "UPDATE Transactions SET return_date = CURDATE(), status = 'RETURNED' WHERE transaction_id = ?";

    String updateBook = 
        "UPDATE Books SET available_copies = available_copies + 1 WHERE book_id = ?";

    try (Connection conn = DBConnection.getConnection()) {

        conn.setAutoCommit(false);

        PreparedStatement findStmt = conn.prepareStatement(findTransaction);
        findStmt.setInt(1, userId);
        findStmt.setInt(2, bookId);

        ResultSet rs = findStmt.executeQuery();

        if (rs.next()) {

            int transactionId = rs.getInt("transaction_id");

            PreparedStatement stmt1 = conn.prepareStatement(updateTransaction);
            stmt1.setInt(1, transactionId);
            stmt1.executeUpdate();

            PreparedStatement stmt2 = conn.prepareStatement(updateBook);
            stmt2.setInt(1, bookId);
            stmt2.executeUpdate();

            conn.commit();
            System.out.println("Book returned successfully!");

        } else {
            conn.rollback();
            System.out.println("No active borrowed record found.");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
