DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       ID VARCHAR(50) PRIMARY KEY,
                       Username VARCHAR(255) NOT NULL,
                       Name VARCHAR(255) NOT NULL,
                       Surname VARCHAR(255) NOT NULL
);

INSERT INTO users
VALUES ('example-user-id-2', 'user-2', 'Testuser', 'Testov');
