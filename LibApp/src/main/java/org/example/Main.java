package org.example;


public class Main {

    private static final String URL = "jdbc:mysql://localhost:3306/libraryApp_db";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static void main(String[] args) {
        LibraryApp app = new LibraryApp(); // creates an instance of the library app
   //     app.searchByTitle("castle");
//        app.checkOutBook("20274");
       app.checkOutBook("25274");
       //app.checkInBook("25274");
        app.checkInBook("48831");
//        app.searchByIsbn("25274");
//        app.searchByIsbn("29716");
//        app.searchByIsbn("83471");


    }
}