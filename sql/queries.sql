-- queries.sql
-- Simulates a state change and validates the result

USE qa_test_db;

-- Simulate an admin approving user #1
UPDATE Users SET account_status = 'ACTIVE' WHERE id = 1;

-- Validation query: this is what the Java program will run to check the result
SELECT account_status FROM Users WHERE id = 1;
