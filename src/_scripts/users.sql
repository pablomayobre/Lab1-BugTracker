-- Users CRUD Operations
-- Create User
INSERT INTO users (username,
                   email,
                   PASSWORD,
                   first_name,
                   last_name,
                   is_admin,
                   is_active)
VALUES (?, ?, ?, ?, ?, ?, ?)
RETURNING *;

-- Login User by Username or Email and Password
SELECT *
FROM users
WHERE (
    username = ?
        OR email = ?
    )
  AND PASSWORD = ?
  AND is_active = TRUE;

-- Update User Username
UPDATE users
SET username = ?
WHERE id = ?
RETURNING *;

-- Update User Email
UPDATE users
SET email = ?
WHERE id = ?
RETURNING *;

-- Update User Password
UPDATE users
SET PASSWORD = ?
WHERE id = ?
RETURNING *;

-- Update User First Name
UPDATE users
SET first_name = ?
WHERE id = ?
RETURNING *;

-- Update User Last Name
UPDATE users
SET last_name = ?
WHERE id = ?
RETURNING *;

-- Update User Admin Status
UPDATE users
SET is_admin = ?
WHERE id = ?
RETURNING *;

-- Update User Active Status
UPDATE users
SET is_active = ?
WHERE id = ?
RETURNING *;

-- Hard Delete User (Dangerous)
DELETE
FROM users
WHERE id = ?;

-- Search Users
SELECT *
FROM users
WHERE (
          username ILIKE ?
              OR email ILIKE ?
              OR first_name ILIKE ?
              OR last_name ILIKE ?
          )
ORDER BY created_at DESC;

-- Get All Users with Memberships on a Given Project
SELECT u.*,
       pm.project_id,
       pm.role_id,
       p.name AS project_name,
       r.name AS role_name
FROM users u
         LEFT JOIN project_members pm ON u.id = pm.user_id
         LEFT JOIN projects p ON pm.project_id = p.id
         LEFT JOIN roles r ON pm.role_id = r.id
WHERE pm.project_id = ?
ORDER BY u.created_at DESC;