/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library.management.system.model;

/**
 *
 * @author Shadrack
 */
public class User {
    private String name;
    private String surname;
    
    
    
    public User(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }
    
    
    public String getName() {
        return name;
    }
    
    
    public String getSurname() {
        return surname;
    }
}
