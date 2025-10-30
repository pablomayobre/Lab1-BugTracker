-- Create roles
INSERT INTO roles (name,
                   can_create_issue,
                   can_edit_issue,
                   can_change_status,
                   can_change_assignee,
                   can_change_estimate,
                   can_change_final_time,
                   can_change_priority,
                   can_write_comment,
                   can_edit_comment,
                   can_be_assigned)
VALUES -- Project Manager
       ('Project Manager',
           -- can_create_issue
        TRUE,
           -- can_edit_issue
        TRUE,
           -- can_change_status
        TRUE,
           -- can_change_assignee
        TRUE,
           -- can_change_estimate
        TRUE,
           -- can_change_final_time
        TRUE,
           -- can_change_priority
        TRUE,
           -- can_write_comment
        TRUE,
           -- can_edit_comment
        TRUE,
           -- can_be_assigned
        TRUE),
       -- Developer
       ('Developer',
           -- can_create_issue
        TRUE,
           -- can_edit_issue
        TRUE,
           -- can_change_status
        FALSE,
           -- can_change_assignee
        FALSE,
           -- can_change_estimate
        FALSE,
           -- can_change_final_time
        FALSE,
           -- can_change_priority
        FALSE,
           -- can_write_comment
        TRUE,
           -- can_edit_comment
        TRUE,
           -- can_be_assigned
        TRUE),
       -- Tester
       ('Tester',
           -- can_create_issue
        TRUE,
           -- can_edit_issue
        TRUE,
           -- can_change_status
        FALSE,
           -- can_change_assignee
        FALSE,
           -- can_change_estimate
        FALSE,
           -- can_change_final_time
        FALSE,
           -- can_change_priority
        FALSE,
           -- can_write_comment
        TRUE,
           -- can_edit_comment
        TRUE,
           -- can_be_assigned
        FALSE);

-- Create admin user
INSERT INTO users (username,
                   email,
                   password_hash,
                   first_name,
                   last_name,
                   is_admin,
                   is_active)
VALUES ('admin',
        'admin@example.com',
        'admin',
        'Admin',
        'User',
        TRUE,
        TRUE);


-- Create projects
INSERT INTO projects (name, description)
VALUES ('Project 1', 'Description 1'),
       ('Project 2', 'Description 2'),
       ('Project 3', 'Description 3');
