-- Add more test data
INSERT INTO users (name, email, password) VALUES ('John Doe', 'john@test.com', 'pass123');
INSERT INTO users (name, email, password) VALUES ('Jane Smith', 'jane@test.com', 'secure456');

-- Select Distinct names
SELECT DISTINCT name FROM users;