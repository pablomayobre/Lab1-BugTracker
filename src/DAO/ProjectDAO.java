package DAO;

import java.util.List;

import model.Project;
import model.User;

public abstract class ProjectDAO implements DAO<Project> {
  public abstract Project get(int id) throws DAOException;
  public abstract List<Project> getAll() throws DAOException;
  public abstract Project add(Project project) throws DAOException;
  public abstract Project update(Project project) throws DAOException;
  public abstract void delete(int id) throws DAOException;

  public abstract List<Project> getUserProjects(User user) throws DAOException;
}
