-- Smart City Guide – Nairobi Digital Twin Platform
-- MySQL Database Setup
-- Run this once before starting the Spring Boot application

CREATE DATABASE IF NOT EXISTS smart_city_guide
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE smart_city_guide;

-- Spring Boot with JPA (ddl-auto=update) will auto-create tables on startup.
-- This file creates the DB and a dedicated user.

-- Create application user (adjust password as needed)
CREATE USER IF NOT EXISTS 'smartcity_user'@'localhost' IDENTIFIED BY 'SmartCity@2024';
GRANT ALL PRIVILEGES ON smart_city_guide.* TO 'smartcity_user'@'localhost';
FLUSH PRIVILEGES;

-- ============================================================
-- Optional: Manual schema (only if NOT using ddl-auto=update)
-- ============================================================

CREATE TABLE IF NOT EXISTS categories (
    category_id   INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(100) UNIQUE NOT NULL,
    sector_type   ENUM('Commercial','Mall','Hospitality','Food','Tourism') NOT NULL
);

CREATE TABLE IF NOT EXISTS locations (
    location_id  INT AUTO_INCREMENT PRIMARY KEY,
    area_name    VARCHAR(100) UNIQUE NOT NULL,
    neighborhood VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS users (
    user_id       INT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50)  UNIQUE NOT NULL,
    email         VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role          ENUM('admin','operator','user') DEFAULT 'user'
);

CREATE TABLE IF NOT EXISTS places (
    place_id    INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    description TEXT,
    category_id INT,
    location_id INT,
    address     VARCHAR(255),
    latitude    DECIMAL(10,8) NOT NULL,
    longitude   DECIMAL(11,8) NOT NULL,
    contact     VARCHAR(50),
    status      ENUM('Fully_Operational','Partial','Under_Maintenance','Closed') DEFAULT 'Fully_Operational',
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(category_id) ON DELETE RESTRICT,
    FOREIGN KEY (location_id) REFERENCES locations(location_id)  ON DELETE RESTRICT,
    INDEX idx_name        (name),
    INDEX idx_category    (category_id),
    INDEX idx_location    (location_id),
    INDEX idx_status      (status)
);

-- ============================================================
-- Hotspot query (FR13)
-- ============================================================
-- SELECT l.area_name, COUNT(p.place_id) AS density
-- FROM places p JOIN locations l ON p.location_id = l.location_id
-- GROUP BY l.area_name
-- ORDER BY density DESC
-- LIMIT 1;
