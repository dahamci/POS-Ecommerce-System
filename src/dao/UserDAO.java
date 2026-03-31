package dao;

import db.DatabaseConnection;
import java.sql.*;

public class UserDAO {

    public boolean validateUser(String username, String password) {

        try {
            Connection conn = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next(); // true if found

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}