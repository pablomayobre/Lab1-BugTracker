package service;

import dao.DAOException;
import dao.ProjectMemberDAO;
import model.Project;
import model.ProjectMember;
import model.User;

import java.util.List;

public class ProjectMemberService {

    private ProjectMemberDAO projectMemberDAO;

    public ProjectMemberService(ProjectMemberDAO projectMemberDAO) {
        this.projectMemberDAO = projectMemberDAO;
    }

    public ProjectMember get(int id) throws ServiceException {
        try {
            return projectMemberDAO.get(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectMemberService.get: " + e.getMessage());
        }
    }

    public List<ProjectMember> getAll() throws ServiceException {
        try {
            return projectMemberDAO.getAll();
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectMemberService.getAll: " + e.getMessage());
        }
    }

    public ProjectMember add(ProjectMember projectMember) throws ServiceException {
        try {
            return projectMemberDAO.add(projectMember);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectMemberService.add: " + e.getMessage());
        }
    }

    public ProjectMember update(ProjectMember projectMember) throws ServiceException {
        try {
            return projectMemberDAO.update(projectMember);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectMemberService.update: " + e.getMessage());
        }
    }

    public void delete(int id) throws ServiceException {
        try {
            projectMemberDAO.delete(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectMemberService.delete: " + e.getMessage());
        }
    }

    public List<ProjectMember> getProjectMembers(Project project) throws ServiceException {
        try {
            return projectMemberDAO.getProjectMembers(project);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectMemberService.getProjectMembers: " + e.getMessage());
        }
    }

    public ProjectMember getProjectMemberForUserAndProject(User user, Project project) throws ServiceException {
        try {
            return projectMemberDAO.getProjectMemberForUserAndProject(user, project);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("ProjectMemberService.getProjectMemberForUserAndProject: " + e.getMessage());
        }
    }
}

