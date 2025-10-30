package dao;

import model.ProjectMember;
import model.Role;

import java.util.List;

public abstract class RoleDAO implements DAO<Role> {
    public abstract Role get(int id) throws DAOException;

    public abstract List<Role> getAll() throws DAOException;

    public abstract Role add(Role role) throws DAOException;

    public abstract Role update(Role role) throws DAOException;

    public abstract void delete(int id) throws DAOException;

    public abstract Role getRolesForProjectMember(ProjectMember projectMember) throws DAOException;
}
