-- Projects CRUD Operations

-- Create Project
INSERT INTO projects (name, description)
VALUES (?, ?)
RETURNING *;

-- Update Project
UPDATE projects
SET name        = ?,
    description = ?,
    updated_at  = now()
WHERE id = ?
RETURNING *;

-- Delete Project
DELETE
FROM projects
WHERE id = ?;

-- List all projects where the user is a member given a user id
SELECT p.*
FROM projects p
         LEFT JOIN project_members pm ON p.id = pm.project_id
         LEFT JOIN users u ON pm.user_id = u.id
WHERE u.id = ?
  AND pm.is_active = true
ORDER BY p.created_at DESC;

-- List all projects
SELECT *
FROM projects
ORDER BY created_at DESC;

-- Get Project and User Role by Project ID and User ID
SELECT p.*, r.*
FROM projects p
         LEFT JOIN project_members pm ON p.id = pm.project_id
         LEFT JOIN roles r ON pm.role_id = r.id
WHERE p.id = ?
  AND pm.user_id = ?;
