package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:sqlite:C:/Users/DELL/OneDrive/Desktop/OOP Project/SalesManagementSystem/sales.db"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}