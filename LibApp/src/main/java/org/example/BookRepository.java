package org.example;
import java.sql.*;
import java.util.ArrayList;

public class BookRepository {
    private static final String URL = "jdbc:mysql://localhost:3306/libraryApp_db";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public BookRepository(){
        // Constructor - database already has the books
    }

    public Book findByIsbn(String isbn){
        String query = "SELECT * FROM books WHERE isbn = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, isbn);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Book(
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("description"),
                        rs.getString("author"),
                        rs.getInt("quantity"),
                        rs.getInt("numCheckedOut")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error finding book by ISBN: " + e.getMessage());
        }
        return null;
    }

    public ArrayList<Book> findByTitle(String keyword){
        ArrayList<Book> booksFound = new ArrayList<>();
        String query = "SELECT * FROM books WHERE LOWER(title) LIKE ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + keyword.toLowerCase() + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                booksFound.add(new Book(
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("description"),
                        rs.getString("author"),
                        rs.getInt("quantity"),
                        rs.getInt("numCheckedOut")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error finding books by title: " + e.getMessage());
        }
        return booksFound;
    }

    public boolean updateCheckOut(String isbn, int numCheckedOut) {
        String query = "UPDATE books SET numCheckedOut = ? WHERE isbn = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, numCheckedOut);
            stmt.setString(2, isbn);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error updating checkout status: " + e.getMessage());
            return false;
        }
    }
}