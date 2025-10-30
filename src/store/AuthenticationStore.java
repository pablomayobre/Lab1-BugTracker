package store;

import model.User;
import sql.UserDAOImpl;

import dao.DAOException;

/**
 * Global authentication store that manages the currently logged-in user.
 */
public class AuthenticationStore {
    private static User currentUser;

    /**
     * Returns the current authenticated user, or null if not logged in.
     */
    public static User getUser() {
        return currentUser;
    }

    /**
     * Attempts to authenticate and set the current user.
     *
     * @param emailOrUsername username or email
     * @param password plain password
     * @return authenticated user
     * @throws DAOException if authentication fails or a data error occurs
     */
    public static User login(String emailOrUsername, String password) throws DAOException {
        UserDAOImpl userDAO = new UserDAOImpl();
        User authenticated = userDAO.login(emailOrUsername, password);
        currentUser = authenticated;
        return authenticated;
    }

    /**
     * Logs out the current user.
     */
    public static void logout() {
        currentUser = null;
    }
}
