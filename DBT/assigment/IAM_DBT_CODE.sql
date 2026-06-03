/* =========================================================
   IAM DATABASE — SETUP
   ========================================================= */

DROP DATABASE IF EXISTS IAM_DB;
CREATE DATABASE IAM_DB;
USE IAM_DB;


/* =========================================================
   TASK 1 — LOSSY JOIN (BEFORE NORMALIZATION)
   Denormalized IAM access table
   ========================================================= */

DROP TABLE IF EXISTS IAM_ACCESS;

CREATE TABLE IAM_ACCESS (
    user_name        VARCHAR(50),
    role_name        VARCHAR(50),
    permission_name  VARCHAR(50)
);

INSERT INTO IAM_ACCESS (user_name, role_name, permission_name) VALUES
('alice',   'admin',  'read'),
('alice',   'admin',  'write'),
('bob',     'editor', 'read'),
('bob',     'editor', 'update'),
('charlie', 'viewer', 'read');


/* =========================================================
   TASK 1 — LOSSLESS JOIN (AFTER NORMALIZATION)
   Proper IAM relational schema with PK/FK
   ========================================================= */

DROP TABLE IF EXISTS ROLE_PERMISSIONS;
DROP TABLE IF EXISTS USER_ROLES;
DROP TABLE IF EXISTS PERMISSIONS;
DROP TABLE IF EXISTS ROLES;
DROP TABLE IF EXISTS USERS;

CREATE TABLE USERS (
    user_id   INT PRIMARY KEY AUTO_INCREMENT,
    username  VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE ROLES (
    role_id   INT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE PERMISSIONS (
    permission_id   INT PRIMARY KEY AUTO_INCREMENT,
    permission_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE USER_ROLES (
    user_id INT,
    role_id INT,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES USERS(user_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (role_id) REFERENCES ROLES(role_id)
        ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE ROLE_PERMISSIONS (
    role_id       INT,
    permission_id INT,
    PRIMARY KEY (role_id, permission_id),
    FOREIGN KEY (role_id) REFERENCES ROLES(role_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (permission_id) REFERENCES PERMISSIONS(permission_id)
        ON DELETE CASCADE ON UPDATE CASCADE
);

/* -------------------------
   Populate Normalized Tables
   ------------------------- */
INSERT INTO USERS (username) VALUES ('alice'), ('bob'),('charlie');
INSERT INTO ROLES (role_name) VALUES ('admin'), ('editor'),('viewer');
INSERT INTO PERMISSIONS (permission_name) VALUES ('read'), ('write'), ('update');
INSERT INTO USER_ROLES (user_id, role_id) VALUES (1,1), (2,2), (3,3);
INSERT INTO ROLE_PERMISSIONS (role_id, permission_id) VALUES (1,1),(1,2), (2,1),(2,3), (3,1);


/* =========================================================
   TASK 2 — PARTITIONING
   BEFORE: Non-partitioned USER_ROLES copy
   ========================================================= */

DROP TABLE IF EXISTS USER_ROLES_FLAT;
CREATE TABLE USER_ROLES_FLAT (
    user_id INT,
    role_id INT
);

INSERT INTO USER_ROLES_FLAT (user_id, role_id) SELECT user_id, role_id FROM USER_ROLES;


/* =========================================================
   TASK 2 — PARTITIONING
   AFTER: HASH-partitioned USER_ROLES
   ========================================================= */

DROP TABLE IF EXISTS USER_ROLES_PART;

CREATE TABLE USER_ROLES_PART (
    user_id INT,
    role_id INT,
    PRIMARY KEY (user_id, role_id)
)
PARTITION BY HASH(user_id)
PARTITIONS 4;

INSERT INTO USER_ROLES_PART (user_id, role_id)
SELECT user_id, role_id
FROM USER_ROLES;


/* =========================================================
   TASK 3 — INDEXING
   BEFORE: USERS without index
   ========================================================= */

DROP TABLE IF EXISTS USERS_NO_INDEX;

CREATE TABLE USERS_NO_INDEX (
    user_id  INT,
    username VARCHAR(50)
);

INSERT INTO USERS_NO_INDEX (user_id, username)
SELECT user_id, username
FROM USERS;


/* =========================================================
   TASK 3 — INDEXING
   AFTER: Add B-Tree indexes
   ========================================================= */

CREATE INDEX idx_username        ON USERS(username);
CREATE INDEX idx_userroles_user  ON USER_ROLES(user_id);
CREATE INDEX idx_userroles_role  ON USER_ROLES(role_id);
CREATE INDEX idx_roleperm_role   ON ROLE_PERMISSIONS(role_id);
CREATE INDEX idx_roleperm_perm   ON ROLE_PERMISSIONS(permission_id);


/* =========================================================
   EXECUTION PLAN QUERIES
   Use VISUAL EXPLAIN on each section
   ========================================================= */

/* ---- Partition BEFORE ---- */
SELECT *
FROM USER_ROLES_FLAT
WHERE user_id = 2;

/* ---- Partition AFTER ---- */
SELECT *
FROM USER_ROLES_PART
WHERE user_id = 2;

/* ---- Index BEFORE ---- */
SELECT *
FROM USERS_NO_INDEX
WHERE username = 'alice';

/* ---- Index AFTER ---- */
SELECT u.username, r.role_name
FROM USERS u
JOIN USER_ROLES ur ON u.user_id = ur.user_id
JOIN ROLES r       ON ur.role_id = r.role_id
WHERE u.username = 'alice';

/* =========================================================
   TASK 4 — PARALLELISM
   BEFORE: Single-thread style query
   ========================================================= */

EXPLAIN
SELECT u.username, r.role_name, p.permission_name
FROM USERS u
JOIN USER_ROLES ur ON u.user_id = ur.user_id
JOIN ROLES r ON ur.role_id = r.role_id
JOIN ROLE_PERMISSIONS rp ON r.role_id = rp.role_id
JOIN PERMISSIONS p ON rp.permission_id = p.permission_id
WHERE u.username = 'alice';

/* =========================================================
   TASK 4 — PARALLELISM
   AFTER: Parallel-friendly query using partitioned table
   ========================================================= */

EXPLAIN
SELECT u.username, r.role_name, p.permission_name
FROM USERS u
JOIN USER_ROLES_PART ur ON u.user_id = ur.user_id
JOIN ROLES r ON ur.role_id = r.role_id
JOIN ROLE_PERMISSIONS rp ON r.role_id = rp.role_id
JOIN PERMISSIONS p ON rp.permission_id = p.permission_id
WHERE u.username = 'alice';

-- Demonstrating Parallel Partition Scan
EXPLAIN PARTITIONS
SELECT *
FROM USER_ROLES_PART
WHERE user_id = 2;

-- Parallel Aggregate Query Example
EXPLAIN
SELECT r.role_name, COUNT(*) AS total_users
FROM USER_ROLES_PART ur
JOIN ROLES r ON ur.role_id = r.role_id
GROUP BY r.role_name;

-- Full Final Query (Optimized IAM Permission Lookup)
SELECT
    u.username,
    r.role_name,
    p.permission_name
FROM USERS u
JOIN USER_ROLES_PART ur ON u.user_id = ur.user_id
JOIN ROLES r ON ur.role_id = r.role_id
JOIN ROLE_PERMISSIONS rp ON r.role_id = rp.role_id
JOIN PERMISSIONS p ON rp.permission_id = p.permission_id
ORDER BY u.username;



-- Distribution Transaction & Distribution Locking
-- Simulate Multiple Database Instances
CREATE DATABASE IAM_DB_NODE1;
CREATE DATABASE IAM_DB_NODE2;

USE IAM_DB_NODE1;
CREATE TABLE USERS (
    user_id INT PRIMARY KEY,
    username VARCHAR(50)
);

USE IAM_DB_NODE2;
CREATE TABLE USERS (
    user_id INT PRIMARY KEY,
    username VARCHAR(50)
);

-- DISTRIBUTED TRANSACTION (XA — REAL METHOD)
-- Start distributed transaction
XA START 'txn_001';

-- Node 1 operation
USE IAM_DB_NODE1;
INSERT INTO USERS VALUES (10, 'ram_node1');

-- Node 2 operation
USE IAM_DB_NODE2;
INSERT INTO USERS VALUES (10, 'ram_node2');

-- End phase
XA END 'txn_001';

-- Prepare phase (Phase 1)
XA PREPARE 'txn_001';

-- Commit phase (Phase 2)
XA COMMIT 'txn_001';

-- If failure
-- Start distributed transaction
XA START 'txn_001';

-- Node 1 operation
USE IAM_DB_NODE1;
INSERT INTO USERS VALUES (10, 'ram_node1');

-- Node 2 operation
USE IAM_DB_NODE2;
INSERT INTO USERS VALUES (10, 'ram_node2');

-- End phase
XA END 'txn_001';

-- Prepare phase (Phase 1)
XA PREPARE 'txn_001';

-- Commit phase (Phase 2)
XA COMMIT 'txn_001';

-- SIMPLE (MANUAL) DISTRIBUTED TRANSACTION
-- Simulate distributed transaction
START TRANSACTION;

-- Node 1
USE IAM_DB_NODE1;
INSERT INTO USERS VALUES (20, 'userA');

-- Node 2
USE IAM_DB_NODE2;
INSERT INTO USERS VALUES (20, 'userA');

COMMIT;

-- DISTRIBUTED LOCKING Method 1: Row-level Lock
START TRANSACTION;

USE IAM_DB_NODE1;

SELECT * FROM USERS
WHERE user_id = 1
FOR UPDATE;

-- Now row is locked

UPDATE USERS
SET username = 'locked_user'
WHERE user_id = 1;

COMMIT;

-- Method 2: Named Lock (Best for Distributed Systems)
-- Acquire lock
SELECT GET_LOCK('global_user_lock', 10);

-- Perform operation
INSERT INTO IAM_DB_NODE1.USERS VALUES (30, 'locked_insert');

INSERT INTO IAM_DB_NODE2.USERS VALUES (30, 'locked_insert');

-- Release lock
SELECT RELEASE_LOCK('global_user_lock');

-- Method 3: Simulate Conflict (for Viva Demo)
-- Session 1:
START TRANSACTION;
SELECT * FROM IAM_DB_NODE1.USERS WHERE user_id = 1 FOR UPDATE;
-- (Do not commit yet)
-- Session 2:
START TRANSACTION;
UPDATE IAM_DB_NODE1.USERS
SET username = 'blocked_user'
WHERE user_id = 1;
-- This will WAIT (lock)

/* =========================================================
   TASK 5 — DISTRIBUTED TRANSACTION & LOCKING
   ========================================================= */

-- Create simulated distributed nodes
CREATE DATABASE IF NOT EXISTS IAM_DB_NODE1;
CREATE DATABASE IF NOT EXISTS IAM_DB_NODE2;

-- Table setup
USE IAM_DB_NODE1;
CREATE TABLE IF NOT EXISTS USERS (user_id INT PRIMARY KEY, username VARCHAR(50));

USE IAM_DB_NODE2;
CREATE TABLE IF NOT EXISTS USERS (user_id INT PRIMARY KEY, username VARCHAR(50));


/* -------------------------
   DISTRIBUTED TRANSACTION (XA)
   ------------------------- */

XA START 'dist_txn_01';

INSERT INTO IAM_DB_NODE1.USERS VALUES (101, 'alice_dist');
INSERT INTO IAM_DB_NODE2.USERS VALUES (101, 'alice_dist');

XA END 'dist_txn_01';
XA PREPARE 'dist_txn_01';
XA COMMIT 'dist_txn_01';


/* -------------------------
   DISTRIBUTED LOCKING
   ------------------------- */

-- Acquire global lock
SELECT GET_LOCK('iam_global_lock', 10);

INSERT INTO IAM_DB_NODE1.USERS VALUES (102, 'bob_locked');
INSERT INTO IAM_DB_NODE2.USERS VALUES (102, 'bob_locked');

-- Release lock
SELECT RELEASE_LOCK('iam_global_lock');


/* -------------------------
   LOCK DEMONSTRATION
   ------------------------- */

-- Run in Session 1
START TRANSACTION;
SELECT * FROM IAM_DB_NODE1.USERS WHERE user_id = 101 FOR UPDATE;

-- Run in Session 2 (will wait)
UPDATE IAM_DB_NODE1.USERS
SET username = 'blocked_update'
WHERE user_id = 101;


-- TASK 4: Cost-Based Plan Selection
-- Step 1: Run BEFORE query

EXPLAIN
SELECT u.username, r.role_name, p.permission_name
FROM USERS u
JOIN USER_ROLES ur ON u.user_id = ur.user_id
JOIN ROLES r ON ur.role_id = r.role_id
JOIN ROLE_PERMISSIONS rp ON r.role_id = rp.role_id
JOIN PERMISSIONS p ON rp.permission_id = p.permission_id
WHERE u.username = 'alice';

-- Step 2: Run AFTER query (optimized)
EXPLAIN
SELECT u.username, r.role_name, p.permission_name
FROM USERS u
JOIN USER_ROLES_PART ur ON u.user_id = ur.user_id
JOIN ROLES r ON ur.role_id = r.role_id
JOIN ROLE_PERMISSIONS rp ON r.role_id = rp.role_id
JOIN PERMISSIONS p ON rp.permission_id = p.permission_id
WHERE u.username = 'alice';

-- Step 3: Partition proof
EXPLAIN
SELECT *
FROM USER_ROLES_PART
WHERE user_id = 2;

-- TASK 5: Estimating Cost of Operations
-- Step 1: Without index
EXPLAIN SELECT * FROM USERS_NO_INDEX WHERE username = 'alice';

-- Step 2: With index
EXPLAIN SELECT * FROM USERS WHERE username = 'alice';

-- Step 3: Join cost
EXPLAIN
SELECT u.username, r.role_name
FROM USERS u
JOIN USER_ROLES ur ON u.user_id = ur.user_id
JOIN ROLES r ON ur.role_id = r.role_id
WHERE u.username = 'alice';

--  TASK 6: Map-Reduce Parallelism
-- Step 1: Partition scan
EXPLAIN SELECT * FROM USER_ROLES_PART WHERE user_id = 2;

-- Step 2: Parallel aggregation
EXPLAIN
SELECT r.role_name, COUNT(*) AS total_users
FROM USER_ROLES_PART ur
JOIN ROLES r ON ur.role_id = r.role_id
GROUP BY r.role_name;


-- Step 3: Final parallel query
SELECT
    u.username,
    r.role_name,
    p.permission_name
FROM USERS u
JOIN USER_ROLES_PART ur ON u.user_id = ur.user_id
JOIN ROLES r ON ur.role_id = r.role_id
JOIN ROLE_PERMISSIONS rp ON r.role_id = rp.role_id
JOIN PERMISSIONS p ON rp.permission_id = p.permission_id
ORDER BY u.username;

-- TASK 7: Buffer Management
-- Step 1: Run query twice
SELECT * FROM USERS WHERE username = 'alice';

-- Step 2: Complex query
SELECT u.username, r.role_name, p.permission_name
FROM USERS u
JOIN USER_ROLES_PART ur ON u.user_id = ur.user_id
JOIN ROLES r ON ur.role_id = r.role_id
JOIN ROLE_PERMISSIONS rp ON r.role_id = rp.role_id
JOIN PERMISSIONS p ON rp.permission_id = p.permission_id;

-- TASK 8: Distributed Transactions & Locking
-- Step 1: XA Transaction
XA START 'dist_txn_01';
INSERT INTO IAM_DB_NODE1.USERS VALUES (201, 'user_xa');
INSERT INTO IAM_DB_NODE2.USERS VALUES (201, 'user_xa');
XA END 'dist_txn_01';
XA PREPARE 'dist_txn_01';
XA COMMIT 'dist_txn_01';
-- Step 2: Verify data
SELECT * FROM IAM_DB_NODE1.USERS;
SELECT * FROM IAM_DB_NODE2.USERS;
-- Step 3: Named Lock
SELECT GET_LOCK('iam_global_lock', 10);

INSERT INTO IAM_DB_NODE1.USERS VALUES (202, 'locked_user');
INSERT INTO IAM_DB_NODE2.USERS VALUES (202, 'locked_user');

SELECT RELEASE_LOCK('iam_global_lock');

-- Session 1:
START TRANSACTION;
SELECT * FROM IAM_DB_NODE1.USERS WHERE user_id = 201 FOR UPDATE;

-- Session 2:
UPDATE IAM_DB_NODE1.USERS
SET username = 'blocked_user'
WHERE user_id = 201;


-- Code for JSON multi model
-- “MySQL supports multi-model databases by combining structured relational tables with semi-structured JSON documents using native JSON functions.”
-- 1. Create JSON-based Multi-Model Table
DROP TABLE IF EXISTS IAM_USER_JSON;

CREATE TABLE IAM_USER_JSON (
    user_id INT PRIMARY KEY,
    user_data JSON
);

-- 2. Insert Nested JSON (Multi-model data): Instead of multiple tables, store roles + permissions inside JSON:
INSERT INTO IAM_USER_JSON VALUES
(1, JSON_OBJECT(
    'username', 'alice',
    'roles', JSON_ARRAY(
        JSON_OBJECT(
            'role_name', 'admin',
            'permissions', JSON_ARRAY('read', 'write')
        )
    )
)),
(2, JSON_OBJECT(
    'username', 'bob',
    'roles', JSON_ARRAY(
        JSON_OBJECT(
            'role_name', 'editor',
            'permissions', JSON_ARRAY('read', 'update')
        )
    )
));


-- 3. Query JSON Data: Extract username
SELECT 
    user_id,
    JSON_EXTRACT(user_data, '$.username') AS username
FROM IAM_USER_JSON;

-- Get roles
SELECT 
    user_id,
    JSON_EXTRACT(user_data, '$.roles') AS roles
FROM IAM_USER_JSON;

-- Get permissions of first role
SELECT 
    JSON_EXTRACT(user_data, '$.roles[0].permissions') AS permissions
FROM IAM_USER_JSON;

-- 4. JSON Search (Filter like relational)
SELECT *
FROM IAM_USER_JSON
WHERE JSON_CONTAINS(
    JSON_EXTRACT(user_data, '$.roles[0].permissions'),
    '"write"'
);

-- 5. Update JSON Data
UPDATE IAM_USER_JSON
SET user_data = JSON_SET(
    user_data,
    '$.roles[0].permissions[2]',
    'delete'
)
WHERE user_id = 1;

-- 6. Convert Relational → JSON (Hybrid Model)
SELECT 
    u.user_id,
    JSON_OBJECT(
        'username', u.username,
        'roles', JSON_ARRAYAGG(
            JSON_OBJECT(
                'role_name', r.role_name,
                'permissions', (
                    SELECT JSON_ARRAYAGG(p.permission_name)
                    FROM ROLE_PERMISSIONS rp
                    JOIN PERMISSIONS p 
                        ON rp.permission_id = p.permission_id
                    WHERE rp.role_id = r.role_id
                )
            )
        )
    ) AS user_json
FROM USERS u
JOIN USER_ROLES ur ON u.user_id = ur.user_id
JOIN ROLES r ON ur.role_id = r.role_id
GROUP BY u.user_id;
