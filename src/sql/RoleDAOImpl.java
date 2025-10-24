package sql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DAO.DAOException;
import DAO.RoleDAO;
import model.ProjectMember;
import model.Role;

public class RoleDAOImpl extends RoleDAO {
    
    @Override
    public List<Role> getAll() throws DAOException {
        List<Role> roles = new ArrayList<>();
        String sql = "SELECT * FROM roles";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Role role = mapResultSetToRole(rs);
                roles.add(role);
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving all roles: " + e.getMessage());
        }
        
        return roles;
    }
    
    @Override
    public Role get(int id) throws DAOException {
        String sql = "SELECT * FROM roles WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToRole(rs);
                } else {
                    throw new DAOException("Role with id " + id + " not found");
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving role with id " + id + ": " + e.getMessage());
        }
    }
    
    @Override
    public Role add(Role role) throws DAOException {
        String sql = "INSERT INTO roles (name, can_create_issue, can_edit_issue, can_change_status, " +
                    "can_change_assignee, can_change_estimate, can_change_final_time, can_change_priority, " +
                    "can_write_comment, can_edit_comment, can_be_assigned) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, role.getName());
            stmt.setBoolean(2, role.getCanCreateIssue());
            stmt.setBoolean(3, role.getCanEditIssue());
            stmt.setBoolean(4, role.getCanChangeStatus());
            stmt.setBoolean(5, role.getCanChangeAssignee());
            stmt.setBoolean(6, role.getCanChangeEstimate());
            stmt.setBoolean(7, role.getCanChangeFinalTime());
            stmt.setBoolean(8, role.getCanChangePriority());
            stmt.setBoolean(9, role.getCanWriteComment());
            stmt.setBoolean(10, role.getCanEditComment());
            stmt.setBoolean(11, role.getCanBeAssigned());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Creating role failed, no rows affected");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long generatedId = generatedKeys.getLong(1);
                    // Fetch the complete role data from database to get all fields including timestamps
                    return get((int) generatedId);
                } else {
                    throw new DAOException("Creating role failed, no ID obtained");
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error creating role: " + e.getMessage());
        }
    }
    
    @Override
    public Role update(Role role) throws DAOException {
        String sql = "UPDATE roles SET name = ?, can_create_issue = ?, can_edit_issue = ?, " +
                    "can_change_status = ?, can_change_assignee = ?, can_change_estimate = ?, " +
                    "can_change_final_time = ?, can_change_priority = ?, can_write_comment = ?, " +
                    "can_edit_comment = ?, can_be_assigned = ? WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, role.getName());
            stmt.setBoolean(2, role.getCanCreateIssue());
            stmt.setBoolean(3, role.getCanEditIssue());
            stmt.setBoolean(4, role.getCanChangeStatus());
            stmt.setBoolean(5, role.getCanChangeAssignee());
            stmt.setBoolean(6, role.getCanChangeEstimate());
            stmt.setBoolean(7, role.getCanChangeFinalTime());
            stmt.setBoolean(8, role.getCanChangePriority());
            stmt.setBoolean(9, role.getCanWriteComment());
            stmt.setBoolean(10, role.getCanEditComment());
            stmt.setBoolean(11, role.getCanBeAssigned());
            stmt.setLong(12, role.getId());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Role with id " + role.getId() + " not found for update");
            }
            
            // Fetch the complete role data from database to get all fields including timestamps
            return get((int) role.getId());
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error updating role: " + e.getMessage());
        }
    }
    
    @Override
    public void delete(int id) throws DAOException {
        String sql = "DELETE FROM roles WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Role with id " + id + " not found for deletion");
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error deleting role: " + e.getMessage());
        }
    }
    
    @Override
    public Role getRolesForProjectMember(ProjectMember projectMember) throws DAOException {
        String sql = "SELECT r.* FROM roles r " +
                    "JOIN project_members pm ON r.id = pm.role_id " +
                    "WHERE pm.id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, projectMember.getId());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToRole(rs);
                } else {
                    throw new DAOException("Role not found for project member with id " + projectMember.getId());
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving role for project member: " + e.getMessage());
        }
    }
    
    private Role mapResultSetToRole(ResultSet rs) throws SQLException {
        Role role = new Role(
            rs.getString("name"),
            rs.getBoolean("can_create_issue"),
            rs.getBoolean("can_edit_issue"),
            rs.getBoolean("can_change_status"),
            rs.getBoolean("can_change_assignee"),
            rs.getBoolean("can_change_estimate"),
            rs.getBoolean("can_change_final_time"),
            rs.getBoolean("can_change_priority"),
            rs.getBoolean("can_write_comment"),
            rs.getBoolean("can_edit_comment"),
            rs.getBoolean("can_be_assigned")
        );
        
        role.setId(rs.getLong("id"));
        
        return role;
    }
}
