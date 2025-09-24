CREATE TABLE IF NOT EXISTS users (
                                     id INTEGER PRIMARY KEY AUTOINCREMENT,
                                     username TEXT NOT NULL UNIQUE,
                                     password TEXT NOT NULL,
                                     role TEXT CHECK(role IN ('STANDARD', 'ADMIN')) NOT NULL
    );
CREATE TABLE IF NOT EXISTS files (
                                     id INTEGER PRIMARY KEY AUTOINCREMENT,
                                     name TEXT NOT NULL,
                                     owner TEXT NOT NULL,
                                     FOREIGN KEY (owner) REFERENCES users(username)
    );