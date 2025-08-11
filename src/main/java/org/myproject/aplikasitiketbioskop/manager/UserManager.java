package org.myproject.aplikasitiketbioskop.manager;

import org.myproject.aplikasitiketbioskop.BioskopApp;
import org.myproject.aplikasitiketbioskop.util.DatabaseUtil;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserManager {

    private final DatabaseUtil db = DatabaseUtil.getInstance();

    public boolean authenticateUser(String email, String password) {

        String query = "SELECT * FROM user WHERE email = ? AND password = ?";

        try (PreparedStatement preparedStatement = db.getConnection().prepareStatement(query)) {
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            // Handle database query error
            e.printStackTrace();
        }
        return false;
    }

    public boolean registerUser(String name, String email, String password) {
        // validasi email & password

        String query = "INSERT INTO user (name, email, password) VALUES (?, ?, ?)";

        try (PreparedStatement preparedStatement = db.getConnection().prepareStatement(query)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateProfile(String name, String email, String password) {
        String query = "UPDATE user SET name = ?, password = ? WHERE email = ?";

        try (PreparedStatement preparedStatement = db.getConnection().prepareStatement(query)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, password);
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
