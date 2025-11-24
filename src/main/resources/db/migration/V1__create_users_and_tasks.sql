-- USERS table
CREATE TABLE users (
    id VARCHAR(255) PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    pin VARCHAR(255),
    verification_status VARCHAR(255) NOT NULL,
    role VARCHAR(255)
);

--  TASKS table
CREATE TABLE tasks (
    id VARCHAR(255) PRIMARY KEY,
    title VARCHAR(255),
    task_id VARCHAR(255),
    description VARCHAR(1000),
    status VARCHAR(50),
    due_date DATE,
    created_date DATE,
    assigned_user_id VARCHAR(255),

    CONSTRAINT fk_user
        FOREIGN KEY (assigned_user_id) REFERENCES users (id)
);
