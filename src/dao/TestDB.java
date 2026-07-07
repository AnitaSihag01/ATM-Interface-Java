package dao;

import singleton.DBConnection;

import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) {
        DBConnection db = DBConnection.getInstance();
        Connection conn = db.getConnection();

        if(conn != null) {
            System.out.println("Singleton connection working!");
        } else {
            System.out.println("Failed to connect.");
        }
    }
}