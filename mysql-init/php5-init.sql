CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);

INSERT IGNORE INTO users (id, name, email) VALUES
(1, 'Nguyen Van A', 'vana@php5.local'),
(2, 'Tran Thi B', 'thib@php5.local');