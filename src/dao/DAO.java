package dao;

import java.util.List;

public interface DAO<T> {
    public List<T> getAll() throws DAOException;

    public T get(int id) throws DAOException;

    public T add(T t) throws DAOException;

    public T update(T t) throws DAOException;

    public void delete(int id) throws DAOException;
}
