package models;

import utils.DBCP;

import java.sql.*;
import java.util.prefs.Preferences;
import org.mindrot.jbcrypt.BCrypt;

public class mUser {
    private int id;
    private String name;
    private String email;
    private String role;

    Preferences prefs = Preferences.userRoot().node("LMS");

    public boolean auth(String email, String password) {
        //query to check if user exists
        String query = "SELECT * FROM Users WHERE email = ?";

        try {
            //connect to the db
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                //if the db returned data 📃
                if(BCrypt.checkpw(password, rs.getString("pass"))){
                    this.id = rs.getInt("uid");
                    this.name = rs.getString("name");
                    this.email = rs.getString("email");
                    this.role = rs.getString("role");
                    return true;
                }
                stmt.close();
                rs.close();
                conn.close();
                return false;
            }
            //close the connection to the db
            stmt.close();
            rs.close();
            conn.close();
            //return the login state
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean checkUser(String email) {
        String query = "SELECT * FROM Users WHERE email = ?";

        try{
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                //if the db returned data 📃
                this.id = rs.getInt("uid");
                this.name = rs.getString("name");
                this.email = rs.getString("email");
                this.role = rs.getString("role");
                //close the connection to the db
                stmt.close();
                rs.close();
                conn.close();
                return true;
            }
            stmt.close();
            rs.close();
            conn.close();
            return false;
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    public boolean logout() {
        prefs.remove("email");

        if(prefs.get("email", null) == null){
            return true;
        }
        return false;
    }

    public boolean addUser(String name, String email, String pass, String role) {
        String query = "INSERT INTO users (name, email, pass, role) VALUES (?, ?, ?, ?)";
        String hashedPass = BCrypt.hashpw(pass, BCrypt.gensalt(12));

        try{
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, hashedPass);
            stmt.setString(4, role);
            //return if the execution is success ✅ of failed ❌
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean updateUser(String name, String email, String pass, String role, int uid) {
        String query = "UPDATE users set name = ?, email = ?, role = ? WHERE uid = ?";

        try{
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, role);
            stmt.setInt(4, uid);
            //return if the execution is success ✅ of failed ❌
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteUser(int uid) {
        String query = "DELETE FROM users WHERE uid = ?";

        try{
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, uid);
            //return if the execution is success ✅ of failed ❌
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean changePass(String pass, int uid) {
        String query = "UPDATE users set pass = ? WHERE uid = ?";

        try{
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, pass);
            stmt.setInt(2, uid);
            //return if the execution is success ✅ of failed ❌
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static java.util.List<String> searchEmails(String query) {
        java.util.List<String> emails = new java.util.ArrayList<>();
        String sql = "SELECT email FROM users WHERE email LIKE ? LIMIT 5";
        try{
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + query + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                emails.add(rs.getString("email"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return emails;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}
