package store;

import model.User;
import service.ServiceException;
import service.UserService;

/**
 * Global authentication store that manages the currently logged-in user.
 */
public class AuthenticationStore {
    private static User currentUser;
    private static UserService userService;

    /**
     * Initialize the AuthenticationStore with a UserService instance.
     * Must be called before using login().
     */
    public static void initialize(UserService service) {
        userService = service;
    }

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
     * @throws ServiceException if authentication fails or a data error occurs
     */
    public static User login(String emailOrUsername, String password) throws ServiceException {
        if (userService == null) {
            throw new ServiceException("AuthenticationStore not initialized. Call initialize() first.");
        }
        User authenticated = userService.login(emailOrUsername, password);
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
