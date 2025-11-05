package service;

import dao.DAOException;
import dao.ProjectDAO;
import model.Project;
import model.User;

import java.util.List;

public class ProjectService {

    private ProjectDAO projectDAO;

    public ProjectService(ProjectDAO projectDAO) {
        this.projectDAO = projectDAO;
    }

    public Project get(int id) throws ServiceException {
        try {
            return projectDAO.get(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectService.get: " + e.getMessage());
        }
    }

    public List<Project> getAll() throws ServiceException {
        try {
            return projectDAO.getAll();
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectService.getAll: " + e.getMessage());
        }
    }

    public Project add(Project project) throws ServiceException {
        try {
            return projectDAO.add(project);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectService.add: " + e.getMessage());
        }
    }

    public Project update(Project project) throws ServiceException {
        try {
            return projectDAO.update(project);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectService.update: " + e.getMessage());
        }
    }

    public void delete(int id) throws ServiceException {
        try {
            projectDAO.delete(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectService.delete: " + e.getMessage());
        }
    }

    public List<Project> getUserProjects(User user) throws ServiceException {
        try {
            return projectDAO.getUserProjects(user);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectService.getUserProjects: " + e.getMessage());
        }
    }
}

