package models;

import utils.DBCP;

import java.sql.*;

public class mAdmin {
    private int temp;

    public int getTotalLecturers() {
        String query = "SELECT COUNT(*) FROM users WHERE role = 'lecturer'";
        try {
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                temp = rs.getInt(1);
                //close the connection to the db
                stmt.close();
                rs.close();
                conn.close();
                return temp;
            }
            //close the connection to the db
            stmt.close();
            rs.close();
            conn.close();
            return 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int getTotalStudents() {
        String query = "SELECT COUNT(*) FROM users WHERE role = 'student'";
        try {
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                temp = rs.getInt(1);
                //close the connection to the db
                stmt.close();
                rs.close();
                conn.close();
                return temp;
            }
            //close the connection to the db
            stmt.close();
            rs.close();
            conn.close();
            return 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int getTotalCourses(){
        String query = "SELECT COUNT(*) FROM courses";
        try {
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                temp = rs.getInt(1);
                //close the connection to the db
                stmt.close();
                rs.close();
                conn.close();
                return temp;
            }
            //close the connection to the db
            stmt.close();
            rs.close();
            conn.close();
            return 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int getAvgPerBatch(){
        String query = "SELECT FLOOR(COUNT(*) / COUNT(DISTINCT batch)) FROM enrollments";
        try {
            Connection conn = DBCP.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                temp = rs.getInt(1);
                //close the connection to the db
                stmt.close();
                rs.close();
                conn.close();
                return temp;
            }
            //close the connection to the db
            stmt.close();
            rs.close();
            conn.close();
            return 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
