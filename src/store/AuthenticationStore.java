package store;

import model.User;

/**
 * Singleton class that manages the current active user globally across the application.
 * This provides a centralized way to access and manage the currently logged-in user
 * without having to pass the user object through multiple component hierarchies.
 */
public class AuthenticationStore {
    private static AuthenticationStore instance;
    private User currentUser;

    // Private constructor to prevent instantiation
    private AuthenticationStore() {
        this.currentUser = null;
    }

    /**
     * Gets the singleton instance of UserStore
     *
     * @return The UserStore instance
     */
    public static synchronized AuthenticationStore getInstance() {
        if (instance == null) {
            instance = new AuthenticationStore();
        }
        return instance;
    }

    /**
     * Sets the current active user
     *
     * @param user The user to set as current active user
     */
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    /**
     * Gets the current active user
     *
     * @return The current active user, or null if no user is logged in
     */
    public User getCurrentUser() {
        return this.currentUser;
    }

    /**
     * Checks if a user is currently logged in
     *
     * @return true if a user is logged in, false otherwise
     */
    public boolean isUserLoggedIn() {
        return this.currentUser != null;
    }

    /**
     * Checks if the current user is an admin
     *
     * @return true if current user is admin, false otherwise
     */
    public boolean isCurrentUserAdmin() {
        return this.currentUser != null && this.currentUser.getIsAdmin();
    }

    /**
     * Clears the current user (used for logout)
     */
    public void clearCurrentUser() {
        this.currentUser = null;
    }

    /**
     * Gets the current user's ID
     *
     * @return The current user's ID, or -1 if no user is logged in
     */
    public long getCurrentUserId() {
        return this.currentUser != null ? this.currentUser.getId() : -1;
    }

    /**
     * Gets the current user's username
     *
     * @return The current user's username, or null if no user is logged in
     */
    public String getCurrentUsername() {
        return this.currentUser != null ? this.currentUser.getUsername() : null;
    }
}
