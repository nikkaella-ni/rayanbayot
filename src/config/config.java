
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class config {

    public static Connection connect() { 
        try { // RELATIVE PATH 
            String url = "jdbc:sqlite:user.db"; 
            return DriverManager.getConnection(url); 
        } catch (SQLException e) { 
            System.out.println("SQLite connection error: " + e.getMessage()); 
            return null; } 
    } 
}

    
    
