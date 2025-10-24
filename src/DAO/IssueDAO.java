package DAO;

import java.util.List;

import model.Issue;
import model.Project;

public abstract class IssueDAO implements DAO<Issue> {
  public abstract Issue get(int id) throws DAOException;
  public abstract List<Issue> getAll() throws DAOException;
  public abstract Issue add(Issue issue) throws DAOException;
  public abstract Issue update(Issue issue) throws DAOException;
  public abstract void delete(int id) throws DAOException;

  public abstract List<Issue> getProjectIssues(Project project) throws DAOException;
}
