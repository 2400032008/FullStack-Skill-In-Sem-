# Database Setup Script

## MySQL Setup Commands

```sql
-- Create Database
CREATE DATABASE IF NOT EXISTS fsadexam;

-- Use the database
USE fsadexam;

-- Display existing tables
SHOW TABLES;

-- Drop existing tickets table (if exists)
DROP TABLE IF EXISTS tickets;

-- View table structure after application runs
DESC tickets;

-- Sample queries
SELECT * FROM tickets;
SELECT COUNT(*) FROM tickets;
SELECT * FROM tickets WHERE status = 'OPEN';
SELECT * FROM tickets WHERE priority = 'HIGH';
SELECT * FROM tickets ORDER BY created_date DESC;

-- Clean all data (if needed)
DELETE FROM tickets;

-- Check current database
SELECT DATABASE();

-- Show MySQL version
SELECT VERSION();
```

## Command Line Setup

### 1. Connect to MySQL
```bash
mysql -u root -p
# Enter your password when prompted
```

### 2. Create Database
```sql
CREATE DATABASE fsadexam;
```

### 3. Create User (Optional - for security)
```sql
CREATE USER 'fsaduser'@'localhost' IDENTIFIED BY 'fsadpassword';
GRANT ALL PRIVILEGES ON fsadexam.* TO 'fsaduser'@'localhost';
FLUSH PRIVILEGES;
```

Then update `hibernate.cfg.xml`:
```xml
<property name="connection.username">fsaduser</property>
<property name="connection.password">fsadpassword</property>
```

### 4. Verify Database
```sql
SHOW DATABASES;
USE fsadexam;
SHOW TABLES;
```

## Database Schema (Auto-created by Hibernate)

```sql
CREATE TABLE `tickets` (
  `ticket_id` int NOT NULL AUTO_INCREMENT,
  `assigned_to` varchar(100) DEFAULT NULL,
  `category` varchar(50) DEFAULT NULL,
  `created_date` datetime NOT NULL,
  `description` varchar(500) DEFAULT NULL,
  `priority` varchar(20) DEFAULT NULL,
  `status` varchar(50) DEFAULT NULL,
  `ticket_name` varchar(100) NOT NULL,
  `updated_date` datetime DEFAULT NULL,
  PRIMARY KEY (`ticket_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
```

## Sample Data Insertion (Optional)

```sql
INSERT INTO tickets (ticket_name, description, created_date, status, priority, category, assigned_to)
VALUES 
('Login Issue', 'Users unable to login', NOW(), 'OPEN', 'HIGH', 'BUG', 'John Doe'),
('Add Dark Mode', 'Implement dark mode', NOW(), 'IN_PROGRESS', 'MEDIUM', 'FEATURE', 'Jane Smith'),
('Performance Issue', 'Slow database queries', NOW(), 'OPEN', 'CRITICAL', 'BUG', 'Bob Johnson');
```

## Useful MySQL Queries

```sql
-- View all tickets
SELECT * FROM tickets;

-- View tickets by status
SELECT * FROM tickets WHERE status = 'OPEN';

-- View high priority tickets
SELECT * FROM tickets WHERE priority = 'HIGH';

-- Count tickets by status
SELECT status, COUNT(*) as count FROM tickets GROUP BY status;

-- Find tickets assigned to specific person
SELECT * FROM tickets WHERE assigned_to = 'John Doe';

-- Update ticket status (manual)
UPDATE tickets SET status = 'CLOSED', updated_date = NOW() WHERE ticket_id = 1;

-- Delete a ticket
DELETE FROM tickets WHERE ticket_id = 1;

-- Get recent tickets
SELECT * FROM tickets ORDER BY created_date DESC LIMIT 5;

-- Clear all tickets
TRUNCATE TABLE tickets;

-- Get tickets by category
SELECT * FROM tickets WHERE category = 'BUG';
```

## Backup & Restore

### Backup Database
```bash
mysqldump -u root -p fsadexam > fsadexam_backup.sql
```

### Restore Database
```bash
mysql -u root -p fsadexam < fsadexam_backup.sql
```

## Troubleshooting Queries

```sql
-- Check database size
SELECT table_name, ROUND(((data_length + index_length) / 1024 / 1024), 2) AS size_in_mb
FROM information_schema.tables
WHERE table_schema = 'fsadexam';

-- Check auto-increment next value
SELECT AUTO_INCREMENT FROM information_schema.TABLES WHERE TABLE_NAME='tickets' AND TABLE_SCHEMA='fsadexam';

-- Verify table exists
SELECT TABLE_NAME FROM information_schema.TABLES WHERE TABLE_SCHEMA = 'fsadexam';

-- Check column information
SELECT COLUMN_NAME, DATA_TYPE, IS_NULLABLE FROM information_schema.COLUMNS 
WHERE TABLE_NAME='tickets' AND TABLE_SCHEMA='fsadexam';
```

## Reset Database

```sql
-- Drop and recreate database
DROP DATABASE fsadexam;
CREATE DATABASE fsadexam;
USE fsadexam;

-- Hibernate will auto-create tables on next run
```

## Notes

- Hibernate automatically creates tables when `hbm2ddl.auto=update`
- First run creates the `tickets` table
- No manual table creation needed if using Hibernate
- All timestamps are automatically managed
- Auto-increment IDs are managed by MySQL
