package com.mycompany.librarymanagementsystem;
import java.sql.Connection;
import java.sql.DriverManager;


public class DBConnection {

    private static Connection con = null;

    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/librarydb",
                    "root",
                    ""   // 
                );
                System.out.println("✅ Database Connected Successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL Driver nahi mila: " + e.getMessage());
            System.out.println("   → mysql-connector-java.jar classpath mein add karo");
        } catch (Exception e) {
            System.out.println("❌ Connection Error: " + e.getMessage());
        }
        return con;
    }
}