-- Users table
CREATE TABLE IF NOT EXISTS users (
                                     id INTEGER PRIMARY KEY AUTO_INCREMENT,
                                     username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL CHECK (role IN ('admin', 'user'))
    );

-- Files table
CREATE TABLE IF NOT EXISTS files (
                                     id INTEGER PRIMARY KEY AUTO_INCREMENT,
                                     file_name VARCHAR(255) NOT NULL,
    file_data BLOB NOT NULL,
    user_id INTEGER NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    );
