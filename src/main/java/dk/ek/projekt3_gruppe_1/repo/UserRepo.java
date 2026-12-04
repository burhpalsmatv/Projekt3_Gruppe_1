package dk.ek.projekt3_gruppe_1.repo;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class UserRepo {
    @Autowired
    private DataSource dataSource;

    // Create

    // Read
    public Integer findUserIdByCredentials(String username, String password) {
        String sql = "SELECT userId FROM user WHERE username = ? AND password = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt("userId") : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not verify login credentials", e);
        }
    }

    public User getUserByID(int userId) {

        String sql = "SELECT * FROM user WHERE userId= ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement statement = con.prepareStatement(sql)) {

            statement.setInt(1, userId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                User user = new User();

                user.setUserId(resultSet.getInt("userId"));
                user.setUsername(resultSet.getString("username"));
                user.setPassword(resultSet.getString("password"));
                user.setRole(resultSet.getString("role"));


                return user;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public String findRoleByCredentials(String username, String password) {
        String sql = "SELECT role FROM user WHERE username = ? AND password = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("role") : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not verify login credentials", e);
        }
    }

    // Update

    // Delete
}
