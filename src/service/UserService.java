package service;

import dao.DAOException;
import dao.UserDAO;
import model.User;

import java.util.List;

public class UserService {

    private UserDAO userDAO;

    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public User get(int id) throws ServiceException {
        try {
            return userDAO.get(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("UserService.get: " + e.getMessage());
        }
    }

    public List<User> getAll() throws ServiceException {
        try {
            return userDAO.getAll();
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("UserService.getAll: " + e.getMessage());
        }
    }

    public User add(User user) throws ServiceException {
        try {
            return userDAO.add(user);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("UserService.add: " + e.getMessage());
        }
    }

    public User update(User user) throws ServiceException {
        try {
            return userDAO.update(user);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("UserService.update: " + e.getMessage());
        }
    }

    public void delete(int id) throws ServiceException {
        try {
            userDAO.delete(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("UserService.delete: " + e.getMessage());
        }
    }

    public void activate(int id) throws ServiceException {
        try {
            userDAO.activate(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("UserService.activate: " + e.getMessage());
        }
    }

    public User login(String email, String password) throws ServiceException {
        try {
            return userDAO.login(email, password);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("UserService.login: " + e.getMessage());
        }
    }

    /**
     * Toggles the active status of a user.
     * If the user is active, deactivates them (soft delete).
     * If the user is inactive, activates them.
     *
     * @param id the user id
     * @throws ServiceException if the operation fails
     */
    public void toggleActive(int id) throws ServiceException {
        try {
            User user = userDAO.get(id);
            if (user.getIsActive()) {
                userDAO.delete(id);
            } else {
                userDAO.activate(id);
            }
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("UserService.toggleActive: " + e.getMessage());
        }
    }
}

