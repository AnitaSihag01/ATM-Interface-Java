package dao;

import bean.Admin;
import singleton.DBConnection;

import java.sql.*;

public class AdminDao{
        public boolean login ( long id, String password){

            String query = "SELECT * FROM admins WHERE admin_id=? AND password=?";

            try (Connection conn = DBConnection.getInstance().getConnection();
                 PreparedStatement ps = conn.prepareStatement(query)) {

                ps.setLong(1, id);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                return rs.next();

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return false;
        }
    // Register new admin
    public boolean newRegister(Admin admin) {

        String checkQuery = "SELECT * FROM admins WHERE email = ?";
        String insertQuery = "INSERT INTO admins(name, email, password) VALUES (?, ?, ?) RETURNING admin_id";


        try (Connection conn = DBConnection.getInstance().getConnection()) {

            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setString(1, admin.getEmail());
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // Email already exists
                System.out.println("This Email is Already Occupied!");
                return false;
            }

            // 3️⃣ Insert new admin
            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
            insertStmt.setString(1, admin.getName());
            insertStmt.setString(2, admin.getEmail());
            insertStmt.setString(3, admin.getPassword());

            ResultSet generatedKeys = insertStmt.executeQuery();
            if (generatedKeys.next()) {
                admin.setId(generatedKeys.getLong(1)); // set auto-generated ID to admin object
            }

            return true; // Registration successful

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }

public void deleteAdmin(String email, String password) {

    String query = "DELETE FROM admins WHERE email = ? AND password = ?";

    try (Connection conn = DBConnection.getInstance().getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, email);
        ps.setString(2, password);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Admin Account Deleted Successfully");
        } else {
            System.out.println("Admin not found or wrong credentials");
        }

    } catch (Exception e) {
        System.out.println("Database Error: " + e.getMessage());
    }
}
    public boolean verification(String email) {
        String query = "SELECT email FROM admins WHERE email= ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()){

            ps.setString(1, email);

            if (rs.next()) {
                return true;

            } else {
                System.out.println("Email Do not Exist");
                return false;

            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }

        return false;
    }

    public String forgotPassword(String email) {
        String query = "SELECT password FROM admins WHERE email= ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)){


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
    public void updatePassword(String email,String newPassword) {
        String query = "UPDATE admins set password = ? where email = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()){

            ps.setString(1, newPassword);
            ps.setString(2, email);

            int rows = ps.executeUpdate();

            if(rows > 0){
                System.out.println("Password Updated Successfully");
                return;
            }else{
                System.out.println("Email not found");
                return ;
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }

    public boolean validationCheckForEmailUpdate(String email, String password) {
        String query = "SELECT email FROM admins WHERE email= ? AND password=?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()){



            ps.setString(1, email);
            ps.setString(2, password);

            if (rs.next()) {
                return true;

            } else {
                System.out.println("Email Do not Exist");
                return false;

            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }

        return false;
    }

    public void updateEmail(String oldEmail,String newEmailID,String password) {
        String query = "UPDATE admins set email = ? where email = ?  AND password = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()){


            ps.setString(1, newEmailID);
            ps.setString(2, oldEmail);
            ps.setString(3, password);

            int rows = ps.executeUpdate();

            if(rows > 0){
                System.out.println("Email ID Updated Successfully");
                return;
            }else{
                System.out.println("Invalid Email or Password");
                return ;
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
}

}