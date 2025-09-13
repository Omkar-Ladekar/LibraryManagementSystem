-- Create database and tables for Library Management System
CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE IF NOT EXISTS users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(100) NOT NULL,
  role ENUM('admin','student') DEFAULT 'student'
);

CREATE TABLE IF NOT EXISTS books (
  book_id INT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  author VARCHAR(200),
  quantity INT DEFAULT 1,
  available INT DEFAULT 1
);

CREATE TABLE IF NOT EXISTS issued_books (
  issue_id INT AUTO_INCREMENT PRIMARY KEY,
  book_id INT,
  user_id INT,
  issue_date DATE,
  return_date DATE,
  status ENUM('issued','returned') DEFAULT 'issued',
  FOREIGN KEY (book_id) REFERENCES books(book_id),
  FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Seed admin user and sample books
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin')
ON DUPLICATE KEY UPDATE password = VALUES(password);

INSERT INTO books (title, author, quantity, available) VALUES
('Introduction to Java', 'Herbert Schildt', 5, 5),
('Data Structures and Algorithms', 'S. Lipschutz', 3, 3)
ON DUPLICATE KEY UPDATE title=VALUES(title);
