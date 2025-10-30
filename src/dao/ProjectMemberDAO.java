package dao;

import model.Project;
import model.ProjectMember;
import model.User;

import java.util.List;

public abstract class ProjectMemberDAO implements DAO<ProjectMember> {
    public abstract ProjectMember get(int id) throws DAOException;

    public abstract List<ProjectMember> getAll() throws DAOException;

    public abstract ProjectMember add(ProjectMember projectMember) throws DAOException;

    public abstract ProjectMember update(ProjectMember projectMember) throws DAOException;

    public abstract void delete(int id) throws DAOException;

    public abstract List<ProjectMember> getProjectMembers(Project project) throws DAOException;

    public abstract ProjectMember getProjectMemberForUserAndProject(User user, Project project) throws DAOException;
}
