CREATE DATABASE IF NOT EXISTS quiz_db;
USE quiz_db;
 
CREATE TABLE IF NOT EXISTS students (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    score      INT NOT NULL,
    total      INT NOT NULL,
    grade      VARCHAR(2) NOT NULL,
    percentage DOUBLE NOT NULL,
    played_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
 