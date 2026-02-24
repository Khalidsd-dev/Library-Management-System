/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.management.system.dao;

import library.management.system.DBConnection;
import library.management.system.model.User;
import java.sql.*;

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
}
