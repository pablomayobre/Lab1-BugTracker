package dao;

import model.User;

import java.util.List;

public abstract class UserDAO implements DAO<User> {
    public abstract User get(int id) throws DAOException;

    public abstract List<User> getAll() throws DAOException;

    public abstract User add(User user) throws DAOException;

    public abstract User update(User user) throws DAOException;

    public abstract void delete(int id) throws DAOException;

    public abstract void activate(int id) throws DAOException;

    public abstract User login(String email, String password) throws DAOException;
}
