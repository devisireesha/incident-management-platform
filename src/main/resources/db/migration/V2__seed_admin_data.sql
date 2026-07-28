-- ============================================
-- Seed Initial Roles
-- ============================================

INSERT INTO roles (
    id,
    name,
    description,
    created_at,
    updated_at
)
VALUES (
           gen_random_uuid(),
           'ADMIN',
           'System Administrator',
           NOW(),
           NOW()
       );

INSERT INTO roles (
    id,
    name,
    description,
    created_at,
    updated_at
)
VALUES (
           gen_random_uuid(),
           'USER',
           'Regular User',
           NOW(),
           NOW()
       );

-- ============================================
-- Seed Admin User
-- Password: admin123
--
-- IMPORTANT:
-- Replace the password below with your own
-- BCrypt hash before running the migration.
-- ============================================

INSERT INTO users (
    id,
    first_name,
    last_name,
    email,
    password,
    enabled,
    account_non_locked,
    account_non_expired,
    credentials_non_expired,
    created_at,
    updated_at
)
VALUES (
           gen_random_uuid(),
           'Admin',
           'User',
           'admin@example.com',

           '$2a$10$LnoWbtpq2uTpkPm/7Kb6U.bvMjERNwgpBZdyS/ScWkWH4ytAncRaq',

           TRUE,
           TRUE,
           TRUE,
           TRUE,
           NOW(),
           NOW()
       );

-- ============================================
-- Assign ADMIN Role
-- ============================================

INSERT INTO user_roles (
    user_id,
    role_id
)
SELECT
    u.id,
    r.id
FROM users u
         JOIN roles r
              ON r.name = 'ADMIN'
WHERE u.email = 'admin@example.com';