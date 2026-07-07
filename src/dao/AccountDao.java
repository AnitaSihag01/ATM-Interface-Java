package dao;

import bean.Account;
import singleton.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDao {

    public Account createAccount(Account account) {

        String insertQuery = "INSERT INTO accounts(user_id, account_number, account_type, balance) VALUES (?, ?, ?, ?) RETURNING account_id";

        try (Connection conn = DBConnection.getInstance().getConnection()) {

            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);

            insertStmt.setLong(1, account.getUserId());
            insertStmt.setLong(2, account.getAccountNumber());
            insertStmt.setString(3, account.getAccountType());
            insertStmt.setDouble(4, account.getBalance());

            ResultSet rs = insertStmt.executeQuery();  // execute only once

            if (rs.next()) {
                account.setAccountId(rs.getLong(1));
                return account;
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return null;
    }

    public long deleteAccount(long accId) {

        long cId = 0;

        String selectQuery = "SELECT user_id FROM accounts WHERE account_id = ?";
        String deleteQuery = "DELETE FROM accounts WHERE account_id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection()) {

            // Step 1: Get Customer ID
            PreparedStatement ps1 = conn.prepareStatement(selectQuery);
            ps1.setLong(1, accId);

            ResultSet rs = ps1.executeQuery();

            if(rs.next()){
                cId = rs.getLong("user_id");
            }

            // Step 2: Delete Account
            PreparedStatement ps2 = conn.prepareStatement(deleteQuery);
            ps2.setLong(1, accId);

            int rows = ps2.executeUpdate();

            if(rows > 0){
                System.out.println("Account Deleted Successfully");
            }else{
                System.out.println("Account not found");
            }

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return cId;
    }
}