/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package library.management.system;

import java.util.Scanner;
import library.management.system.dao.BookDAO;
import library.management.system.dao.TransactionDAO;
import library.management.system.dao.UserDAO;
import library.management.system.model.Book;
import library.management.system.model.User;

/**
 *
 * @author Shadrack
 */
public class LibraryManagementSystem {
private static final String[] menu = {"Add Book", "View Book", "Add User", "Borrow Book", "Return Book", "Exit"};

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner scanner = new Scanner(System.in);
        
        
        
        BookDAO bookDAO = new BookDAO();
        UserDAO userDAO = new UserDAO();
        TransactionDAO transactionDAO = new TransactionDAO();
        
        
        
        while(true){
            print("\n***** LIBRARY SYTEM ******");

            for (int i = 0, count = 1; i < menu.length; i++, count++) {
                print(count + ". " + menu[i]);
            }
            
            
            System.out.print("Enter Option: ");
            int choice = scanner.nextInt();
            
            
            switch(choice) {
                case 1:
                    scanner.nextLine();
                    print("Title: ");
                    String title = scanner.nextLine();
                    print("ISBN: ");
                    String isbn = scanner.nextLine();
                    print("Copies: ");
                    int copies = scanner.nextInt();
                    bookDAO.addBook(new Book(title, isbn, copies));
                    break;

                case 2:
                    bookDAO.viewBooks();
                    break;

                case 3:
                    scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Surname: ");
                    String surname = scanner.nextLine();
                    userDAO.addUser(new User(name, surname));
                    break;

                case 4:
                    System.out.print("User ID: ");
                    int userId = scanner.nextInt();
                    System.out.print("Book ID: ");
                    int bookId = scanner.nextInt();
                    transactionDAO.borrowBook(userId, bookId);
                    break;

                case 5:
                    System.out.print("Transaction ID: ");
                    int transactionId = scanner.nextInt();
                    System.out.print("Book ID: ");
                    int returnBookId = scanner.nextInt();
                    transactionDAO.returnBook(transactionId, returnBookId);
                    break;

                case 6:
                    System.exit(0);
            }
            
            
        }
        

    }
    
    
    
    public static void print(String message) {
        System.out.println(message);
    }
}
