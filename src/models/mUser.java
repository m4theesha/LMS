package models;

import utils.DBCP;

import java.sql.*;
import java.util.*;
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

    public boolean updateUser(String name, String email, String role, String sEmail) {
        String query = "UPDATE users set name = ?, email = ?, role = ? WHERE email = ?";

        try{
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, role);
            stmt.setString(4, sEmail);
            //return if the execution is success ✅ of failed ❌
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteUser(String email) {
        String query = "DELETE FROM users WHERE email = ?";

        try{
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, email);
            //return if the execution is success ✅ of failed ❌
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean changePass(String email, String pass) {
        String query = "UPDATE users set pass = ? WHERE email = ?";
        String hashedPass = BCrypt.hashpw(pass, BCrypt.gensalt(12));

        try{
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, hashedPass);
            stmt.setString(2, email);
            //return if the execution is success ✅ of failed ❌
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Map<String, String> getUserDataByEmail(String email) {
        Map<String, String> data = new HashMap<>();
        String query = "SELECT name, email, role FROM users WHERE email = ?";

        try {
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                //if the db returned data 📃
                data.put("return", "true");
                data.put("name", rs.getString("name"));
                data.put("email", rs.getString("email"));
                data.put("role", rs.getString("role"));
                //close the connection to the db
                stmt.close();
                rs.close();
                conn.close();

                return data;
            }
            stmt.close();
            rs.close();
            conn.close();

            data.put("return", "false");
            return data;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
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
