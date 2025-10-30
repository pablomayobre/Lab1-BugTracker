package sql;

import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import dao.DAOException;
import dao.UserDAO;

public class UserDAOImpl extends UserDAO {

    @Override
    public List<User> getAll() throws DAOException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, username, email, first_name, last_name, is_admin, is_active, created_at FROM users ORDER BY created_at DESC";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                User user = mapResultSetToUser(rs);
                users.add(user);
            }

        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving all users: " + e.getMessage());
        }

        return users;
    }

    @Override
    public User get(int id) throws DAOException {
        String sql = "SELECT id, username, email, first_name, last_name, is_admin, is_active, created_at FROM users WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                } else {
                    throw new DAOException("User with id " + id + " not found");
                }
            }

        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving user with id " + id + ": " + e.getMessage());
        }
    }

    @Override
    public User add(User user) throws DAOException {
        String sql = "INSERT INTO users (username, email, password_hash, first_name, last_name, is_admin, is_active) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPasswordHash());
            stmt.setString(4, user.getFirstName());
            stmt.setString(5, user.getLastName());
            stmt.setBoolean(6, user.getIsAdmin());
            stmt.setBoolean(7, user.getIsActive());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Creating user failed, no rows affected");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long generatedId = generatedKeys.getLong(1);
                    // Fetch the complete user data from database to get all fields including timestamps
                    return get((int) generatedId);
                } else {
                    throw new DAOException("Creating user failed, no ID obtained");
                }
            }

        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error creating user: " + e.getMessage());
        }
    }

    @Override
    public User update(User user) throws DAOException {
        boolean shouldUpdatePassword = user.getPasswordHash() != null;
        String sql = shouldUpdatePassword
                ? "UPDATE users SET username = ?, email = ?, first_name = ?, last_name = ?, is_admin = ?, is_active = ?, password_hash = ? WHERE id = ?"
                : "UPDATE users SET username = ?, email = ?, first_name = ?, last_name = ?, is_admin = ?, is_active = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {


            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getFirstName());
            stmt.setString(4, user.getLastName());
            stmt.setBoolean(5, user.getIsAdmin());
            stmt.setBoolean(6, user.getIsActive());
            if (shouldUpdatePassword) {
                stmt.setString(7, user.getPasswordHash());
                stmt.setLong(8, user.getId());
            } else {
                stmt.setLong(7, user.getId());
            }

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("User with id " + user.getId() + " not found for update");
            }

            // Fetch the complete user data from database to get all fields including timestamps
            return get((int) user.getId());

        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error updating user: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) throws DAOException {
        // Soft delete: deactivate the user instead of removing the row
        String sql = "UPDATE users SET is_active = FALSE WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("User with id " + id + " not found or already inactive");
            }

        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error deactivating user: " + e.getMessage());
        }
    }

    @Override
    public void activate(int id) throws DAOException {
        String sql = "UPDATE users SET is_active = TRUE WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("User with id " + id + " not found");
            }

        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error activating user: " + e.getMessage());
        }
    }

    @Override
    public User login(String email, String password) throws DAOException {
        String sql = "SELECT id, username, email, first_name, last_name, is_admin, is_active, created_at FROM users WHERE (username = ? OR email = ?) AND password_hash = ? AND is_active = TRUE";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, email);
            stmt.setString(3, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                } else {
                    throw new DAOException("Invalid credentials or user not active");
                }
            }

        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error during login: " + e.getMessage());
        }
    }

    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User user = new User(
                rs.getString("username"),
                rs.getString("email"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getBoolean("is_admin"),
                rs.getBoolean("is_active")
        );

        user.setId(rs.getLong("id"));

        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            user.setCreatedAt(createdAt.toLocalDateTime());
        }

        return user;
    }
}
