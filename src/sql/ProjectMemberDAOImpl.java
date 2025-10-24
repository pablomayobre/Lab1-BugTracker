package sql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DAO.DAOException;
import DAO.ProjectMemberDAO;
import model.Project;
import model.ProjectMember;
import model.User;

public class ProjectMemberDAOImpl extends ProjectMemberDAO {
    
    @Override
    public List<ProjectMember> getAll() throws DAOException {
        List<ProjectMember> projectMembers = new ArrayList<>();
        String sql = "SELECT * FROM project_members ORDER BY joined_at DESC";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ProjectMember projectMember = mapResultSetToProjectMember(rs);
                projectMembers.add(projectMember);
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving all project members: " + e.getMessage());
        }
        
        return projectMembers;
    }
    
    @Override
    public ProjectMember get(int id) throws DAOException {
        String sql = "SELECT * FROM project_members WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToProjectMember(rs);
                } else {
                    throw new DAOException("Project member with id " + id + " not found");
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving project member with id " + id + ": " + e.getMessage());
        }
    }
    
    @Override
    public ProjectMember add(ProjectMember projectMember) throws DAOException {
        String sql = "INSERT INTO project_members (user_id, project_id, role_id, is_active) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setLong(1, projectMember.getUserId());
            stmt.setLong(2, projectMember.getProjectId());
            stmt.setLong(3, projectMember.getRoleId());
            stmt.setBoolean(4, projectMember.getIsActive());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Creating project member failed, no rows affected");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long generatedId = generatedKeys.getLong(1);
                    // Fetch the complete project member data from database to get all fields including timestamps
                    return get((int) generatedId);
                } else {
                    throw new DAOException("Creating project member failed, no ID obtained");
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error creating project member: " + e.getMessage());
        }
    }
    
    @Override
    public ProjectMember update(ProjectMember projectMember) throws DAOException {
        String sql = "UPDATE project_members SET user_id = ?, project_id = ?, role_id = ?, is_active = ? WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, projectMember.getUserId());
            stmt.setLong(2, projectMember.getProjectId());
            stmt.setLong(3, projectMember.getRoleId());
            stmt.setBoolean(4, projectMember.getIsActive());
            stmt.setLong(5, projectMember.getId());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Project member with id " + projectMember.getId() + " not found for update");
            }
            
            return projectMember;
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error updating project member: " + e.getMessage());
        }
    }
    
    @Override
    public void delete(int id) throws DAOException {
        String sql = "DELETE FROM project_members WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Project member with id " + id + " not found for deletion");
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error deleting project member: " + e.getMessage());
        }
    }
    
    @Override
    public List<ProjectMember> getProjectMembers(Project project) throws DAOException {
        List<ProjectMember> projectMembers = new ArrayList<>();
        String sql = "SELECT * FROM project_members WHERE project_id = ? ORDER BY joined_at DESC";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, project.getId());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ProjectMember projectMember = mapResultSetToProjectMember(rs);
                    projectMembers.add(projectMember);
                }
            }
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving project members: " + e.getMessage());
        }
        
        return projectMembers;
    }
    
    @Override
    public ProjectMember getProjectMemberForUserAndProject(User user, Project project) throws DAOException {
        String sql = "SELECT * FROM project_members WHERE user_id = ? AND project_id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, user.getId());
            stmt.setLong(2, project.getId());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToProjectMember(rs);
                } else {
                    throw new DAOException("Project member not found for user " + user.getId() + " and project " + project.getId());
                }
            }
        
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving project member for user and project: " + e.getMessage());
        }
    }
    
    private ProjectMember mapResultSetToProjectMember(ResultSet rs) throws SQLException {
        ProjectMember projectMember = new ProjectMember(
            rs.getLong("user_id"),
            rs.getLong("project_id"),
            rs.getLong("role_id"),
            rs.getBoolean("is_active")
        );
        
        projectMember.setId(rs.getLong("id"));
        
        Timestamp joinedAt = rs.getTimestamp("joined_at");
        if (joinedAt != null) {
            projectMember.setJoinedAt(joinedAt.toLocalDateTime());
        }
        
        return projectMember;
    }
}
