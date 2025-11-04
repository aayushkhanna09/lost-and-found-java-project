-- 1. Create the database
CREATE DATABASE IF NOT EXISTS lostfound_db;
USE lostfound_db;

-- 2. Create the 'users' table (with the 'password' fix)
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id VARCHAR(20) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    password VARCHAR(50) NOT NULL, -- Fixed from 'password_hash'
    is_admin BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 3. Create the 'categories' table
CREATE TABLE categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(50) NOT NULL,
    description TEXT
);

-- 4. Create the 'items' table (with 'category_id' and 'status' fixes)
CREATE TABLE items (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    category_id INT, -- Fixed from 'category.id'
    title VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    status VARCHAR(50) NOT NULL, -- Fixed from ENUM for simplicity
    location VARCHAR(200),
    date_lost_found DATE,
    image_path VARCHAR(500),
    contact_info VARCHAR(200),
    is_verified BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

-- 5. Add the required sample data
INSERT INTO categories (category_name) VALUES 
('Electronics'), 
('Books'), 
('Keys'), 
('Other');