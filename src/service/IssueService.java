package service;

import dao.DAOException;
import dao.IssueDAO;
import model.Issue;
import model.Project;

import java.util.List;

public class IssueService {

    private IssueDAO issueDAO;

    public IssueService(IssueDAO issueDAO) {
        this.issueDAO = issueDAO;
    }

    public Issue get(int id) throws ServiceException {
        try {
            return issueDAO.get(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("IssueService.get: " + e.getMessage());
        }
    }

    public List<Issue> getAll() throws ServiceException {
        try {
            return issueDAO.getAll();
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("IssueService.getAll: " + e.getMessage());
        }
    }

    public Issue add(Issue issue) throws ServiceException {
        try {
            return issueDAO.add(issue);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("IssueService.add: " + e.getMessage());
        }
    }

    public Issue update(Issue issue) throws ServiceException {
        try {
            return issueDAO.update(issue);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("IssueService.update: " + e.getMessage());
        }
    }

    public void delete(int id) throws ServiceException {
        try {
            issueDAO.delete(id);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("IssueService.delete: " + e.getMessage());
        }
    }

    public List<Issue> getProjectIssues(Project project) throws ServiceException {
        try {
            return issueDAO.getProjectIssues(project);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServiceException("IssueService.getProjectIssues: " + e.getMessage());
        }
    }
}

