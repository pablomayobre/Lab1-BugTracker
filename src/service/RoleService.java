package service;

import dao.DAOException;
import dao.RoleDAO;
import model.ProjectMember;
import model.Role;

import java.util.List;

public class RoleService {

    private RoleDAO roleDAO;

    public RoleService(RoleDAO roleDAO) {
        this.roleDAO = roleDAO;
    }

    public Role get(int id) throws ServiceException {
        try {
            return roleDAO.get(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("RoleService.get: " + e.getMessage());
        }
    }

    public List<Role> getAll() throws ServiceException {
        try {
            return roleDAO.getAll();
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("RoleService.getAll: " + e.getMessage());
        }
    }

    public Role add(Role role) throws ServiceException {
        try {
            return roleDAO.add(role);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("RoleService.add: " + e.getMessage());
        }
    }

    public Role update(Role role) throws ServiceException {
        try {
            return roleDAO.update(role);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("RoleService.update: " + e.getMessage());
        }
    }

    public void delete(int id) throws ServiceException {
        try {
            roleDAO.delete(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("RoleService.delete: " + e.getMessage());
        }
    }

    public Role getRolesForProjectMember(ProjectMember projectMember) throws ServiceException {
        try {
            return roleDAO.getRolesForProjectMember(projectMember);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("RoleService.getRolesForProjectMember: " + e.getMessage());
        }
    }
}

