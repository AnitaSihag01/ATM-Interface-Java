package dao;

import bean.User;
import singleton.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminUserDao {
    public boolean addCustomer(User user) {
        String checkQuery = "SELECT * FROM users WHERE email = ?";
        String insertQuery = "INSERT INTO users(name, email, password,address,phone) VALUES (?, ?, ?,?,?)";

        try (Connection conn = DBConnection.getInstance().getConnection()) {

            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setString(1, user.getEmail());
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // Email already exists
                System.out.println("This Email is Already Occupied!");
                return false;
            }

            PreparedStatement insertStmt = conn.prepareStatement(insertQuery,PreparedStatement.RETURN_GENERATED_KEYS);
            insertStmt.setString(1, user.getName());
            insertStmt.setString(2, user.getEmail());
            insertStmt.setString(3, user.getPassword());
            insertStmt.setString(4, user.getAddress());
            insertStmt.setString(5, user.getPhone());

            int rows = insertStmt.executeUpdate();

            if (rows > 0) {
                ResultSet generatedKeys = insertStmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    user.setUserId(generatedKeys.getLong(1));
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
        return false;
}

    public boolean deleteCustomer(long cID) {
        String query = "DELETE FROM users WHERE user_id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setLong(1, cID);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return false;
    }

    public void listOfAllCustomers() {
        String query = "SELECT *  FROM users";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {

                long user_id = rs.getLong("user_id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String password = rs.getString("password");
                String address = rs.getString("address");
                String phone = rs.getString("phone");

                System.out.println("User ID: " + user_id);
                System.out.println("Name: " + name);
                System.out.println("Email: " + email);
                System.out.println("Password: " + password);
                System.out.println("Address: " + address);
                System.out.println("Phone: " + phone);
                System.out.println("---------------------------");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

    }
}
