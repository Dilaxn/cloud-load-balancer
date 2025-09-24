GRANT ALL PRIVILEGES ON *.* TO 'root'@'%' IDENTIFIED BY 'root' WITH GRANT OPTION;
FLUSH PRIVILEGES;

CREATE DATABASE IF NOT EXISTS cloud_load_balancer;
USE cloud_load_balancer;
CREATE TABLE users (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50) NOT NULL UNIQUE,
                       password VARCHAR(50) NOT NULL,
                       role ENUM('STANDARD', 'ADMIN') NOT NULL
);
CREATE TABLE files (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       file_name VARCHAR(255) NOT NULL UNIQUE,
                       file_content LONGBLOB NOT NULL,
                       user_id INT NOT NULL,
                       FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

