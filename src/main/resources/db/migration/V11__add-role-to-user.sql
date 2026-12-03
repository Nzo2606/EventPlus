-- =====================================================================
-- V11: adds the `role` column to `users` and fills it for existing rows.
--
-- The role mirrors the UserRole enum (PARTICIPANT, ORGANIZER, ADMIN).
-- `participant` and `organizer` are JOINED subtables of `users`: a row
-- exists in one of them when the user is a participant or an organizer.
-- =====================================================================


-- 1) Add the column as NULLABLE first. Existing rows have no role yet,
--    so a NOT NULL column could not be added to a table that has data.
ALTER TABLE users
    ADD COLUMN role VARCHAR(20) NULL;


-- 2) Users that have a row in `participant` get the PARTICIPANT role.
UPDATE users u
    INNER JOIN participant p ON p.id = u.id
SET u.role = 'PARTICIPANT';


-- 3) Users that have a row in `organizer` get the ORGANIZER role.
--    This runs after step 2, so if a user exists in both subtables
--    (inconsistent data), ORGANIZER wins.
UPDATE users u
    INNER JOIN organizer o ON o.id = u.id
SET u.role = 'ORGANIZER';


-- 4) Users in neither subtable (e.g. created directly as administrators)
--    get the ADMIN role, the only remaining valid value.
UPDATE users
SET role = 'ADMIN'
WHERE role IS NULL;


-- 5) Validate: every user must now have a valid role.
--    Ensure the column is NOT NULL and only accepts the enum values.
ALTER TABLE users
    MODIFY COLUMN role VARCHAR(20) NOT NULL;

ALTER TABLE users
    ADD CONSTRAINT chk_users_role
        CHECK (role IN ('PARTICIPANT', 'ORGANIZER', 'ADMIN'));
