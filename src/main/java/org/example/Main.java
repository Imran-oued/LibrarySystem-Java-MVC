package org.example;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- 📚 University Library System 📚 ---");

        try (Connection conn = DatabaseHandler.getConnection()) {
            System.out.println("✅ Connected to Database.");

            Statement stmt = conn.createStatement();

            // 1. Create the table (The Structure)
            String createTableSQL = "CREATE TABLE IF NOT EXISTS books (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "title TEXT NOT NULL," +
                    "author TEXT NOT NULL" +
                    ");";
            stmt.execute(createTableSQL);
            System.out.println("🛠️  Table 'books' verified/created.");

            // 2. Add a book (The Data)
            String addBookSQL = "INSERT INTO books (title, author) VALUES ('Clean Code', 'Robert C. Martin');";
            stmt.execute(addBookSQL);
            System.out.println("📖 Added: 'Clean Code' to the library.");

            // 3. Show all books (The Proof)
            System.out.println("\n--- Current Library Inventory ---");
            ResultSet rs = stmt.executeQuery("SELECT * FROM books;");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + " | Title: " + rs.getString("title") + " | Author: " + rs.getString("author"));
            }

        } catch (Exception e) {
            System.out.println("❌ Critical Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}