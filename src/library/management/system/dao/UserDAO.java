/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.management.system.dao;

import library.management.system.DBConnection;
import library.management.system.model.User;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Shadrack
 */
public class UserDAO {
    
    public void addUser(User user) {
        
        String sql = "INSERT INTO Users (user_name, user_surname) VALUES (?,?)";
        
        try(Connection conn = DBConnection.getConnection()){
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getSurname());
            pstmt.execute();
            
            System.out.println("User added successfully!");
        }
        catch(Exception ex) {
            ex.printStackTrace();
        }
    }
    
    
    public void viewUsers() {
        String sql = "SELECT * FROM Users";
        
        try(Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                ) {
            
            while(rs.next()) {
                System.out.println(rs.getString("user_id") + " | " + 
                        rs.getString("user_name") + " | " + 
                        rs.getString("user_surname")
                );
            }
            
        } catch (SQLException ex) {
            System.out.println("Failed to get Users.");
        }
        
    }
    
    
    public void updateUser(int userId, String newName, String newSurname) {

    String sql = "UPDATE Users SET user_name = ?, user_surname = ? WHERE user_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, newName);
        stmt.setString(2, newSurname);
        stmt.setInt(3, userId);

        int rows = stmt.executeUpdate();

        if (rows > 0)
            System.out.println("User updated successfully!");
        else
            System.out.println("User not found.");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    public void deleteUser(int userId) {

    String sql = "DELETE FROM Users WHERE user_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, userId);

        int rows = stmt.executeUpdate();

        if (rows > 0)
            System.out.println("User deleted successfully!");
        else
            System.out.println("User not found.");

    } catch (Exception e) {
//        e.printStackTrace();
        System.out.println("Cannot remove User because they still posses library books.");
    }
}
    
    
    
}
