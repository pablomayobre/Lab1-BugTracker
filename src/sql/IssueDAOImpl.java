package sql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DAO.DAOException;
import DAO.IssueDAO;
import model.Issue;
import model.Project;

public class IssueDAOImpl extends IssueDAO {
    
    @Override
    public List<Issue> getAll() throws DAOException {
        List<Issue> issues = new ArrayList<>();
        String sql = "SELECT * FROM issues ORDER BY created_at DESC";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Issue issue = mapResultSetToIssue(rs);
                issues.add(issue);
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving all issues: " + e.getMessage());
        }
        
        return issues;
    }
    
    @Override
    public Issue get(int id) throws DAOException {
        String sql = "SELECT * FROM issues WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToIssue(rs);
                } else {
                    throw new DAOException("Issue with id " + id + " not found");
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving issue with id " + id + ": " + e.getMessage());
        }
    }
    
    @Override
    public Issue add(Issue issue) throws DAOException {
        String sql = "INSERT INTO issues (title, description, status, priority, severity, " +
                    "reporter_id, assignee_id, project_id, issue_number, estimated_time, execution_time) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, issue.getTitle());
            stmt.setString(2, issue.getDescription());
            stmt.setString(3, issue.getStatus());
            stmt.setString(4, issue.getPriority());
            stmt.setString(5, issue.getSeverity());
            stmt.setLong(6, issue.getReporterId());
            stmt.setLong(7, issue.getAssigneeId());
            stmt.setLong(8, issue.getProjectId());
            stmt.setInt(9, issue.getIssueNumber());
            stmt.setInt(10, issue.getEstimatedTime());
            stmt.setInt(11, issue.getExecutionTime());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Creating issue failed, no rows affected");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    long generatedId = generatedKeys.getLong(1);
                    // Fetch the complete issue data from database to get all fields including timestamps
                    return get((int) generatedId);
                } else {
                    throw new DAOException("Creating issue failed, no ID obtained");
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error creating issue: " + e.getMessage());
        }
    }
    
    @Override
    public Issue update(Issue issue) throws DAOException {
        String sql = "UPDATE issues SET title = ?, description = ?, status = ?, priority = ?, " +
                    "severity = ?, reporter_id = ?, assignee_id = ?, project_id = ?, " +
                    "issue_number = ?, estimated_time = ?, execution_time = ?, updated_at = now() " +
                    "WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, issue.getTitle());
            stmt.setString(2, issue.getDescription());
            stmt.setString(3, issue.getStatus());
            stmt.setString(4, issue.getPriority());
            stmt.setString(5, issue.getSeverity());
            stmt.setLong(6, issue.getReporterId());
            stmt.setLong(7, issue.getAssigneeId());
            stmt.setLong(8, issue.getProjectId());
            stmt.setInt(9, issue.getIssueNumber());
            stmt.setInt(10, issue.getEstimatedTime());
            stmt.setInt(11, issue.getExecutionTime());
            stmt.setLong(12, issue.getId());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Issue with id " + issue.getId() + " not found for update");
            }
            
            // Fetch the complete issue data from database to get all fields including timestamps
            return get((int) issue.getId());
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error updating issue: " + e.getMessage());
        }
    }
    
    @Override
    public void delete(int id) throws DAOException {
        String sql = "DELETE FROM issues WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DAOException("Issue with id " + id + " not found for deletion");
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error deleting issue: " + e.getMessage());
        }
    }
    
    @Override
    public List<Issue> getProjectIssues(Project project) throws DAOException {
        List<Issue> issues = new ArrayList<>();
        String sql = "SELECT * FROM issues WHERE project_id = ? ORDER BY created_at DESC";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, project.getId());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Issue issue = mapResultSetToIssue(rs);
                    issues.add(issue);
                }
            }
            
        } catch (SQLException | ConnectionException e) {
            throw new DAOException("Error retrieving project issues: " + e.getMessage());
        }
        
        return issues;
    }
    
    private Issue mapResultSetToIssue(ResultSet rs) throws SQLException {
        Issue issue = new Issue(
            rs.getString("title"),
            rs.getString("description"),
            rs.getString("status"),
            rs.getString("priority"),
            rs.getString("severity"),
            rs.getLong("reporter_id"),
            rs.getLong("assignee_id"),
            rs.getLong("project_id"),
            rs.getInt("issue_number"),
            rs.getInt("estimated_time"),
            rs.getInt("execution_time")
        );
        
        issue.setId(rs.getLong("id"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            issue.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            issue.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        return issue;
    }
}
