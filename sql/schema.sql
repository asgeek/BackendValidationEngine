-- schema.sql
-- Creates the mock QA test database and Users table

CREATE DATABASE IF NOT EXISTS qa_test_db;

USE qa_test_db;

CREATE TABLE Users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    email VARCHAR(100),
    account_status VARCHAR(20)
);
