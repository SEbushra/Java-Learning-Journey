package com.educationalplatformbackend.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import com.educationalplatformbackend.Model.Role;
import com.educationalplatformbackend.Model.User;

import com.educationalplatformbackend.database.DatabaseConnection;

public class MySQLUserRepository implements UserRepository {

    @Override
    public void save(User user) {
        String sql = "INSERT INTO users (full_name, email, hashed_password, role) VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);) {
            statement.setString(1, user.getFullName());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getHashedPassword());
            statement.setString(4, user.getRole().name());
            statement.executeUpdate();
        }

        catch (SQLException e) {
            throw new RuntimeException("Failed to save user.", e);
        }

    }

    @Override
    public boolean existsByEmail(String email) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);) {

            statement.setString(1, email);

            ResultSet resultSet = statement.executeQuery();

            resultSet.next();

            int count = resultSet.getInt(1);

            return count > 0;
        }

        catch (SQLException e) {
            throw new RuntimeException("Failed to check email.", e);
        }
    }

    @Override
    public Optional<User> findUserById(int id) {
        String sql = "SELECT * FROM users WHERE id= ?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();) {
            statement.setInt(1, id);

            if (resultSet.next()) {
                User user = new User(
                        resultSet.getInt("id"),
                        resultSet.getString("full_name"),
                        resultSet.getString("email"),
                        resultSet.getString("hashed_password"),
                        Role.valueOf(resultSet.getString("role")));

                return Optional.of(user);
            }

            return Optional.empty();
        }

        catch (SQLException e) {
            throw new RuntimeException("Failed to find user.", e);
        }

    }

    @Override
    public Optional<User> findUserByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email= ?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();) {
            statement.setString(1, email);

            if (resultSet.next()) {
                User user = new User(
                        resultSet.getInt("id"),
                        resultSet.getString("full_name"),
                        resultSet.getString("email"),
                        resultSet.getString("hashed_password"),
                        Role.valueOf(resultSet.getString("role")));

                return Optional.of(user);
            }

            return Optional.empty();
        }

        catch (SQLException e) {
            throw new RuntimeException("Failed to find user.", e);
        }

    }

    @Override
    public boolean existsByEmailAndIdNot(String email, int id) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ? AND id != ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);) {
            statement.setString(1, email);
            statement.setInt(2, id);

            try (ResultSet resultSet = statement.executeQuery();) {
                resultSet.next();

                return resultSet.getInt(1) > 0;
            }

        }

        catch (SQLException e) {
            throw new RuntimeException("Failed to find user.", e);
        }
    }

    @Override
    public void update(User user) {
        String sql = "UPDATE users SET full_name = ?, email = ?, hashed_password = ?, role = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);) {
            statement.setString(1, user.getFullName());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getHashedPassword());
            statement.setString(4, user.getRole().name());
            statement.setInt(5, user.getId());
            statement.executeUpdate();
        }

        catch (SQLException e) {
            throw new RuntimeException("Failed to update user.", e);
        }
    }

}
