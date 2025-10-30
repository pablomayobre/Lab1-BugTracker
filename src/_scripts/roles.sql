-- Roles CRUD Operations
-- Create Role
INSERT INTO roles (name,
                   can_create_issue,
                   can_edit_issue,
                   can_change_status,
                   can_change_assignee,
                   can_change_estimate,
                   can_change_final_time,
                   can_change_priority,
                   can_write_comment,
                   can_edit_comment)
VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
RETURNING *;

-- Read Role by ID
SELECT *
FROM roles
WHERE id = ?;

-- Read all roles
SELECT *
FROM roles;

-- Update Role
UPDATE roles
SET name                  = ?,
    can_create_issue      = ?,
    can_edit_issue        = ?,
    can_change_status     = ?,
    can_change_assignee   = ?,
    can_change_estimate   = ?,
    can_change_final_time = ?,
    can_change_priority   = ?,
    can_write_comment     = ?,
    can_edit_comment      = ?
WHERE id = ?
RETURNING *;

-- Delete Role
DELETE
FROM roles
WHERE id = ?;