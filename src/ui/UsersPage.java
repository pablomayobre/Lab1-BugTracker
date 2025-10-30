package ui;

import model.User;
import sql.UserDAOImpl;
import store.AuthenticationStore;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import dao.DAOException;
import dao.UserDAO;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

public class UsersPage extends JPanel {
    private JScrollPane scrollPane;
    private JTable usersTable;
    private DefaultTableModel tableModel;
    private List<User> users;

    public UsersPage() {
        super();
        initializeComponents();
        loadUsers();
    }

    private void initializeComponents() {
        this.setLayout(new BorderLayout());

        // Create header section
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 0));

        // Create title and description section
        JPanel titleSection = new JPanel(new BorderLayout(0, 2));
        JLabel titleLabel = new JLabel("Manage Users");
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 16f));
        JLabel descriptionLabel = new JLabel("Add, update and delete users from the app");
        descriptionLabel.setFont(descriptionLabel.getFont().deriveFont(Font.ITALIC));

        titleSection.add(titleLabel, BorderLayout.NORTH);
        titleSection.add(descriptionLabel, BorderLayout.SOUTH);

        // Create buttons panel for EAST side
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        JButton addUserButton = new JButton("Add User");
        addUserButton.addActionListener(e -> openAddUserDialog());

        buttonsPanel.add(addUserButton);

        headerPanel.add(titleSection, BorderLayout.WEST);
        headerPanel.add(buttonsPanel, BorderLayout.EAST);

        // Create table
        createUsersTable();

        // Add components to main panel
        this.add(headerPanel, BorderLayout.NORTH);
        this.add(scrollPane, BorderLayout.CENTER);
    }

    private void createUsersTable() {
        // Define column names
        String[] columnNames = {"Username", "Email", "First Name", "Last Name", "Status", "Created", ""};

        // Create table model
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 6; // Only Actions column is editable
            }

            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 6) {
                    return JButton.class; // Actions
                }
                return String.class;
            }
        };

        // Create table
        usersTable = new JTable(tableModel);
        usersTable.setRowHeight(30);
        usersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Set custom cell renderer for tooltips
        usersTable.setDefaultRenderer(Object.class, new TooltipCellRenderer());

        // Set column widths
        usersTable.getColumnModel().getColumn(0).setPreferredWidth(120); // Username
        usersTable.getColumnModel().getColumn(1).setPreferredWidth(200); // Email
        usersTable.getColumnModel().getColumn(2).setPreferredWidth(100); // First Name
        usersTable.getColumnModel().getColumn(3).setPreferredWidth(100); // Last Name
        usersTable.getColumnModel().getColumn(4).setPreferredWidth(80);  // Status
        usersTable.getColumnModel().getColumn(5).setPreferredWidth(120); // Created
        usersTable.getColumnModel().getColumn(6).setPreferredWidth(60);  // Actions

        // Create scroll pane
        scrollPane = new JScrollPane(usersTable);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    }

    private void loadUsers() {
        try {
            UserDAO userDAO = new UserDAOImpl();
            users = userDAO.getAll();
            populateTable();
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading users: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateTable() {
        // Clear existing data
        tableModel.setRowCount(0);

        // Add user data to table
        for (User user : users) {
            LocalDateTime createdAt = user.getCreatedAt();
            String status = determineUserStatus(user);
            Object[] rowData = {
                    user.getUsername(),
                    user.getEmail(),
                    user.getFirstName(),
                    user.getLastName(),
                    status,
                    createdAt != null
                            ? new SimpleDateFormat("MMM dd, yyyy")
                            .format(Date.from(createdAt
                                    .atZone(ZoneId.systemDefault())
                                    .toInstant()))
                            : "N/A",
                    "..." // Placeholder for actions column
            };
            tableModel.addRow(rowData);
        }

        // Add action buttons to each row
        addActionButtons();
    }

    private void addActionButtons() {
        TableColumn actionsColumn = usersTable.getColumnModel().getColumn(6);
        actionsColumn.setCellRenderer(new ActionButtonRenderer());
        actionsColumn.setCellEditor(new ActionButtonEditor());
    }

    private String determineUserStatus(User user) {
        if (!user.getIsActive()) {
            return "Inactive";
        } else if (user.getIsAdmin()) {
            return "Admin";
        } else {
            return "User";
        }
    }

    private void openAddUserDialog() {
        AddUserDialog dialog = new AddUserDialog((Frame) SwingUtilities.getWindowAncestor(this), this);
        dialog.setVisible(true);
    }

    public void refreshUsersTable() {
        loadUsers();
    }


    // Action button renderer
    private static class ActionButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ActionButtonRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            setText("...");
            setBackground(isSelected ? table.getSelectionBackground() : table.getBackground());
            return this;
        }
    }

    // Action button editor
    private class ActionButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private int row;

        public ActionButtonEditor() {
            super(new JCheckBox());
            button = new JButton("...");
            button.addActionListener(e -> {
                if (row >= 0 && row < users.size()) {
                    showUserActionMenu(row);
                }
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            this.row = row;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return "...";
        }
    }

    private void showUserActionMenu(int row) {
        if (row < 0 || row >= users.size()) return;

        User user = users.get(row);
        JPopupMenu popupMenu = new JPopupMenu();

        JMenuItem editItem = new JMenuItem("Edit User");
        editItem.addActionListener(e -> editUser(user));
        popupMenu.add(editItem);

        boolean isCurrentUser = AuthenticationStore.getInstance().getCurrentUserId() == user.getId();

        JMenuItem toggleActiveItem = new JMenuItem(user.getIsActive() ? "Deactivate User" : "Activate User");
        if (isCurrentUser) {
            toggleActiveItem.setEnabled(false);
            toggleActiveItem.setToolTipText("Cannot deactivate your own account");
        } else {
            toggleActiveItem.addActionListener(e -> toggleUserActive(user));
        }
        popupMenu.add(toggleActiveItem);

        popupMenu.addSeparator();

        JMenuItem deleteItem = new JMenuItem("Delete User");
        if (isCurrentUser) {
            deleteItem.setEnabled(false);
            deleteItem.setToolTipText("Cannot delete your own account");
        } else {
            deleteItem.addActionListener(e -> deleteUser(user));
        }
        popupMenu.add(deleteItem);

        // Show popup menu at the button location
        Rectangle cellRect = usersTable.getCellRect(row, 6, true);
        Point location = new Point(cellRect.x + cellRect.width, cellRect.y + cellRect.height);
        SwingUtilities.convertPointToScreen(location, usersTable);
        popupMenu.show(usersTable, location.x - usersTable.getLocationOnScreen().x, location.y - usersTable.getLocationOnScreen().y);
    }

    private void editUser(User user) {
        EditUserDialog dialog = new EditUserDialog((Frame) SwingUtilities.getWindowAncestor(this), this, user);
        dialog.setVisible(true);
    }

    private void toggleUserActive(User user) {
        try {
            UserDAO userDAO = new UserDAOImpl();
            user.setIsActive(!user.getIsActive());
            userDAO.update(user);
            refreshUsersTable();

        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error updating user: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteUser(User user) {
        int result = JOptionPane.showConfirmDialog(
                this,
                "This action will permanently delete user '" + user.getUsername() + "' and all associated data.\n" +
                        "This action cannot be undone.",
                "Delete User '" + user.getUsername() + "'?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (result == JOptionPane.YES_OPTION) {
            try {
                UserDAO userDAO = new UserDAOImpl();
                userDAO.delete((int) user.getId());
                refreshUsersTable();
            } catch (DAOException ex) {
                JOptionPane.showMessageDialog(this, "Error deleting user: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Custom cell renderer that adds tooltips for truncated content
    private static class TooltipCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (c instanceof JLabel label) {
                String text = label.getText();

                // Set tooltip to the full text content
                if (text != null && !text.isEmpty()) {
                    label.setToolTipText(text);
                } else {
                    label.setToolTipText(null);
                }
            }

            return c;
        }
    }
}
