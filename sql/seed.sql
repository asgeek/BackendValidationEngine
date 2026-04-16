-- seed.sql
-- Inserts 3 mock users, all starting in the PENDING state

USE qa_test_db;

INSERT INTO Users (username, email, account_status) VALUES ('testuser1', 'testuser1@example.com', 'PENDING');
INSERT INTO Users (username, email, account_status) VALUES ('testuser2', 'testuser2@example.com', 'PENDING');
INSERT INTO Users (username, email, account_status) VALUES ('testuser3', 'testuser3@example.com', 'PENDING');
