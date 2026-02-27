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
private static final String[] menu = {
    "Add Book", 
    "View Book", 
    "Update Book", 
    "Delete Book",
    "Add User",
    "Update User",
    "Delete User", 
    "View User", 
    "Borrow Book", 
    "Return Book", 
    "Exit"
};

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
            
            
            System.out.print("\nEnter Option: ");
            int choice = scanner.nextInt();
            
            
            switch(choice) {
                // Validation Check Implemented
                case 1:
                    scanner.nextLine();
                    
                    // initialize variables
                    String title = "";
                    String isbn = "";
                    int copies = 0;
                    
                    do {
                        print("Title: ");
                        title = scanner.nextLine();
                    }
                    while(!hasInput(title));
                    
                    do{
                    print("ISBN: ");
                    isbn = scanner.nextLine();
                    }
                    while(!hasInput(isbn));
                    
                    
                    
                    do{
                        print("Copies: ");
                        copies = scanner.nextInt();
                        
                    }
                    while(copies <= 0);
                    
                    bookDAO.addBook(new Book(title, isbn, copies));
                    
                    break;

                case 2:
                    // Validation Check Implemented
                    bookDAO.viewBooks();
                    break;
                    
                case 3:
                    int book_id;
                    String newTitle;
                    String newIsbn;
                    int newCopies;
                    
                    // Validation Check Implemented
                    
                        print("Book ID: ");
                        book_id = scanner.nextInt();
                        scanner.nextLine();
                    
                    do{
                        print("Title: ");
                        newTitle = scanner.nextLine();
                    }
                    while(!hasInput(newTitle));
                    
                    do{
                        print("ISBN: ");
                        newIsbn = scanner.nextLine();
                    }
                    while(!hasInput(newIsbn));
                    
                    do{
                        print("Copies: ");
                        newCopies = scanner.nextInt();
                    }
                    while(!hasInput(String.valueOf(newCopies)));
                    
                   
                    
                    
                    bookDAO.updateBook(book_id, newTitle, newIsbn, newCopies);
                    break;
                    
                    
                case 4:
                    // Validation Check Implemented
                    int b_id;
                    
        
                    print("Book ID: ");
                    b_id = scanner.nextInt();
                   scanner.nextLine();

                    bookDAO.deleteBook(b_id);
                    break;
                   
                case 5:
                    scanner.nextLine();
                    
                    String name = "";
                    String surname = "";
                    
                    do {
                    
                    System.out.print("Name: ");
                    name = scanner.nextLine();
                    }
                    while(!hasInput(name));
                    
                    
                    
                    do{
                        System.out.print("Surname: ");
                        surname = scanner.nextLine();
                    
                    }
                    while(hasInput(surname));
                   
                    
                    userDAO.addUser(new User(name, surname));
                    
                    break;
                    
                case 6:
                    
                    int user_id;
                    String newName;
                    String newSurname;
                    
                   
                    print("User ID: ");
                    user_id = scanner.nextInt();
                    scanner.nextLine(); // Clear Buffer
                    
                    do{
                        print("Name: ");
                        newName = scanner.nextLine();
                    }
                    while(!hasInput(newName));
                    
                    do{
                        print("Surname: ");
                        newSurname = scanner.nextLine();
                    }
                    while(!hasInput(newSurname));
                    
                    userDAO.updateUser(user_id, newName, newSurname);
                    break;
                    
                case 7:
                    int u_id;
                    
                    print("User ID: ");
                    u_id = scanner.nextInt();
                    scanner.nextLine();
                    
                    userDAO.deleteUser(u_id);
                    break;
                    
                case 8:
                    // Get All Users from Database
                    userDAO.viewUsers();
                    break;
                    
                 
                case 9:
                    
                    // Validation Check not implemented yet!
                    
                    System.out.print("User ID: ");
                    int userId = scanner.nextInt();
                    System.out.print("Book ID: ");
                    int bookId = scanner.nextInt();
                    transactionDAO.borrowBook(userId, bookId);
                    break;

                case 10:
                    //Validation Check not implemented yet
                   
                    System.out.print("User ID: ");
                    int UID = scanner.nextInt();
                    
                    System.out.print("Book ID: ");
                    int returnBookId = scanner.nextInt();
                    transactionDAO.returnBook(UID,returnBookId);
                    break;

                case 11:
                    System.exit(0);
                    
                default:
                    print("Invalid Input, Try Again.");
            }
            
            
        }
        

    }
    
    // Has Input Validation
    public static boolean hasInput(String input) {
        if(input.isBlank()) {
            System.out.println("Please Enter the Requered Input!");
            return false;
            
        }
        else{
            return true;
        }
    }
    
    public static void print(String message) {
        System.out.println(message);
    }
}
