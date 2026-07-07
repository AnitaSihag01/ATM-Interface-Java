package dao;

import singleton.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao {
    public boolean login(String email, String password) {
        String query = "SELECT * FROM users WHERE email=? AND password=?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            System.out.println("Error:" + e.getSQLState());
            return false;
        }
    }

    public String forgotPassword(String email) {
        String query = "SELECT password FROM users WHERE email= ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {


            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {

                String password = rs.getString("password");
                return password;

            } else {

                return null;

            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
        return null;
    }

    public boolean validateEmail(String email) {
        String checkQuery = "SELECT email FROM users WHERE email = ?";

        try (Connection conn = DBConnection.getInstance().getConnection()) {

            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setString(1, email);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error:" + e.getSQLState());
        }

        return false;
    }


    public String updatePassword(String email, String newPassword) {
        String query = "UPDATE users set password = ? where email = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)){

            ps.setString(1, newPassword);
            ps.setString(2, email);


            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                newPassword =rs.getString("newPassword");
            }


        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
        return newPassword;
    }

    public String updateEmail(String email, String newEmailId) {

        String query = "UPDATE users SET email = ? WHERE email = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, newEmailId);
            ps.setString(2, email);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return newEmailId;
            } else {
                return null;
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }

        return null;
    }
}
