INSERT INTO users (username, password, role)
SELECT 'admin', 'admin123', 'ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');

INSERT INTO users (username, password, role)
SELECT 'worker1', 'worker123', 'WORKER'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'worker1');

INSERT INTO users (username, password, role)
SELECT 'engineer1', 'engineer123', 'ENGINEER'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'engineer1');
