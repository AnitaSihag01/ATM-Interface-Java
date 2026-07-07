package dao;

import bean.TransactionStatus;
import bean.TransactionType;
import singleton.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDao {
    public double checkBalance(long accID) {
        String query = "SELECT balance  FROM accounts WHERE user_id=?";
        double balance = 0;
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setLong(1, accID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                 balance=rs.getDouble("balance");
            }
            }catch(SQLException e){
                System.out.println("Error:" + e.getMessage());
            }
        return balance;
    }

    public TransactionStatus deposit(long accId, double amount) {

        String query = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

        try(Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(query)){

            ps.setDouble(1, amount);
            ps.setLong(2, accId);

            int rows = ps.executeUpdate();

            if(rows > 0){
                return TransactionStatus.SUCCESS;
            }

        }catch(SQLException e){
            System.out.println("Error: " + e.getMessage());
        }

        return TransactionStatus.FAILED;
    }
    public boolean saveTransaction(long accId, double amount, TransactionType type, String status) {

        String query = "INSERT INTO transactions(account_id, type, amount, status) VALUES (?, ?, ?, ?)";

        try(Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(query)){

            ps.setLong(1, accId);
            ps.setString(2, type.name());
            ps.setDouble(3, amount);
            ps.setString(4, status);

            int rows = ps.executeUpdate();

            if(rows > 0){
                return true;
            }

        }catch(SQLException e){
            System.out.println("Error: " + e.getMessage());
        }

        return false;
    }
}
