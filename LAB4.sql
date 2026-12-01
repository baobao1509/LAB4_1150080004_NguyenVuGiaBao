USE master;
GO
IF DB_ID(N'LAB4_DHSocket') IS NULL CREATE DATABASE LAB4_DHSocket;
GO
USE LAB4_DHSocket;
GO
IF OBJECT_ID(N'dbo.EventHistory', N'U') IS NULL CREATE TABLE dbo.EventHistory (id BIGINT IDENTITY(1,1) PRIMARY KEY, event_time DATETIME2(0) NOT NULL DEFAULT SYSDATETIME(), actor NVARCHAR(80) NOT NULL, action_name NVARCHAR(100) NOT NULL, result_status NVARCHAR(50) NOT NULL);
GO
USE master;
GO
IF NOT EXISTS (SELECT 1 FROM sys.server_principals WHERE name=N'lab4_user') CREATE LOGIN lab4_user WITH PASSWORD=N'LabUser@2026', CHECK_POLICY=ON;
GO
USE LAB4_DHSocket;
GO
IF NOT EXISTS (SELECT 1 FROM sys.database_principals WHERE name=N'lab4_user') CREATE USER lab4_user FOR LOGIN lab4_user;
GO
GRANT SELECT, INSERT ON dbo.EventHistory TO lab4_user;
GO

-- DU LIEU GIA LAP: chi dung de kiem thu giao dien lich su.
INSERT INTO dbo.EventHistory (actor, action_name, result_status)
VALUES
(N'Alice', N'GENERATE KEY', N'SUCCESS'),
(N'Bob', N'GENERATE KEY', N'SUCCESS'),
(N'Alice', N'MAKE SECRET KEY', N'SUCCESS'),
(N'Bob', N'MAKE SECRET KEY', N'SUCCESS'),
(N'Alice', N'SAVE A.TXT', N'SUCCESS'),
(N'Bob', N'SAVE B.TXT', N'SUCCESS'),
(N'DESCS', N'ENCRYPT', N'SUCCESS'),
(N'DESCS', N'DECRYPT', N'SUCCESS'),
(N'Server', N'START 12345', N'SUCCESS'),
(N'Client', N'CONNECT', N'SUCCESS'),
(N'Server', N'ACCEPT', N'SUCCESS'),
(N'Client', N'SEND', N'SUCCESS'),
(N'Server', N'RECEIVE', N'SUCCESS'),
(N'Client', N'DISCONNECT', N'SUCCESS');
GO
SELECT * FROM dbo.EventHistory ORDER BY id DESC;
GO
