USE msdb;
GO

IF OBJECT_ID('users', 'U') IS NOT NULL
    DROP TABLE users;
GO

CREATE TABLE users (
                       ID NVARCHAR(50) PRIMARY KEY,
                       Username NVARCHAR(255) NOT NULL,
                       Name NVARCHAR(255) NOT NULL,
                       Surname NVARCHAR(255) NOT NULL
);
GO

INSERT INTO users
VALUES ('example-user-id-1', 'user-1', 'User', 'Userenko');
GO
