package sql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DAO.DAOException;
import DAO.ProjectDAO;
import model.Project;
import model.User;

public class ProjectDAOImpl extends ProjectDAO {
    
    @Override
    public List<Project> getAll() throws DAOException {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT * FROM projects ORDER BY created_at DESC";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Project project = mapResultSetToProject(rs);
                projects.add(project);
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving all projects: " + e.getMessage());
        }
        
        return projects;
    }
    
    @Override
    public Project get(int id) throws DAOException {
        String sql = "SELECT * FROM projects WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToProject(rs);
                } else {
                    throw new DAOException("Project with id " + id + " not found");
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving project with id " + id + ": " + e.getMessage());
        }
    }
    
    @Override
    public Project add(Project project) throws DAOException {
        String sql = "INSERT INTO projects (name, description) VALUES (?, ?)";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, project.getName());
            stmt.setString(2, project.getDescription());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Creating project failed, no rows affected");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long generatedId = generatedKeys.getLong(1);
                    // Fetch the complete project data from database to get all fields including timestamps
                    return get((int) generatedId);
                } else {
                    throw new DAOException("Creating project failed, no ID obtained");
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error creating project: " + e.getMessage());
        }
    }
    
    @Override
    public Project update(Project project) throws DAOException {
        String sql = "UPDATE projects SET name = ?, description = ?, updated_at = now() WHERE id = ?";
        
        try {
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, project.getName());
            stmt.setString(2, project.getDescription());
            stmt.setLong(3, project.getId());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Project with id " + project.getId() + " not found for update");
            }
            
            // Fetch the complete project data from database to get all fields including timestamps
            return get((int) project.getId());
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error updating project: " + e.getMessage());
        }
    }
    
    @Override
    public void delete(int id) throws DAOException {
        String sql = "DELETE FROM projects WHERE id = ?";
        
        try {
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setLong(1, id);
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Project with id " + id + " not found for deletion");
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error deleting project: " + e.getMessage());
        }
    }
    
    @Override
    public List<Project> getUserProjects(User user) throws DAOException {
        List<Project> projects = new ArrayList<>();
       
        try {
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt;

            if (user.getIsAdmin()) {
              String sql = "SELECT * FROM projects ORDER BY created_at DESC";
              stmt = conn.prepareStatement(sql);
          } else {
              String sql = "SELECT p.* FROM projects p " +
                    "LEFT JOIN project_members pm ON p.id = pm.project_id " +
                    "LEFT JOIN users u ON pm.user_id = u.id " +
                    "WHERE u.id = ? AND pm.is_active = true " +
                    "ORDER BY p.created_at DESC";
              stmt = conn.prepareStatement(sql);
              stmt.setLong(1, user.getId());
          }

            ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    Project project = mapResultSetToProject(rs);
                    projects.add(project);
                }
            
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving user projects: " + e.getMessage());
        }
        
        return projects;
    }
    
    private Project mapResultSetToProject(ResultSet rs) throws SQLException {
        Project project = new Project(
            rs.getString("name"),
            rs.getString("description")
        );
        
        project.setId(rs.getLong("id"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            project.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            project.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return project;
    }
}
