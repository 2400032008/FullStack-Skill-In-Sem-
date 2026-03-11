# QUICK START GUIDE - Ticket Hibernate HQL Project

## Step-by-Step Setup Instructions

### 1. Prerequisites Check

Verify you have installed:
```bash
java -version          # Should be Java 11 or higher
mvn -version          # Should be Maven 3.6+
mysql --version       # Should be MySQL 8.0+
```

### 2. MySQL Database Setup

#### Option A: Using MySQL Command Line

```bash
mysql -u root -p
```

Then execute:

```sql
CREATE DATABASE IF NOT EXISTS fsadexam;
USE fsadexam;
```

#### Option B: Using MySQL Workbench

1. Open MySQL Workbench
2. Create a new SQL tab
3. Run the above SQL commands

### 3. Update Hibernate Configuration

**File**: `src/main/resources/hibernate.cfg.xml`

Update these properties:

```xml
<!-- Update username if not 'root' -->
<property name="connection.username">root</property>

<!-- Update password to your MySQL password -->
<property name="connection.password">root</property>

<!-- Update hostname/port if not localhost:3306 -->
<property name="connection.url">jdbc:mysql://localhost:3306/fsadexam?createDatabaseIfNotExist=true&serverTimezone=UTC</property>
```

### 4. Project Setup

```bash
# Navigate to project directory
cd c:\FSAD\TicketHibernateHQL

# Clean and install dependencies
mvn clean install
```

This will download ~50MB of dependencies. Be patient!

### 5. Run the Application

#### Method 1: Using Maven
```bash
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

#### Method 2: In VS Code
1. Install "Extension Pack for Java" extension
2. Open `src/main/java/com/klef/fsad/exam/ClientDemo.java`
3. Click the "Run" button (▶) above the main method
4. Select "Run Java" option

#### Method 3: In IDE (IntelliJ/Eclipse)
1. Right-click on `ClientDemo.java`
2. Select "Run ClientDemo.main()"

### 6. Expected Output

When started, you should see:

```
========================================
  TICKET MANAGEMENT SYSTEM - HQL DEMO  
========================================

========== MENU ==========
1. Insert Sample Tickets
2. Insert New Ticket
3. Update Ticket Name by ID
4. Update Ticket Status by ID
5. Display All Tickets
6. Delete Ticket by ID
7. Search Tickets by Status
8. Exit
=========================
Enter your choice:
```

### 7. Test the Features

**Test 1: Insert Sample Tickets**
```
Enter your choice: 1
✓ Sample tickets inserted successfully!
```

**Test 2: Display All Tickets**
```
Enter your choice: 5
========== ALL TICKETS ==========
Ticket{ticketId=1, name='Login Page Issue', ...}
...
```

**Test 3: Update Ticket Name**
```
Enter your choice: 3
Enter ticket ID: 1
Enter new ticket name: Fixed Login Issue
✓ Ticket name updated successfully!
```

**Test 4: Update Ticket Status**
```
Enter your choice: 4
Enter ticket ID: 1
Enter new status (OPEN/IN_PROGRESS/CLOSED): CLOSED
✓ Ticket status updated successfully!
```

### 8. Git Repository Setup

```bash
# Initialize git repository
git init

# Add all files
git add .

# Create first commit
git commit -m "Initial commit: Hibernate HQL Ticket Management System"

# Create main branch
git branch -M main

# Add remote (replace with your GitHub repo URL)
git remote add origin https://github.com/your-username/TicketHibernateHQL.git

# Push to GitHub
git push -u origin main
```

### 9. Common Issues & Solutions

#### Issue: "Connection refused - MySQL not running"
**Solution**: 
```bash
# Windows
net start MySQL80

# Linux/Mac
brew services start mysql-server
# or
sudo systemctl start mysql
```

#### Issue: "Access denied for user 'root'@'localhost'"
**Solution**: 
1. Verify MySQL password is correct in `hibernate.cfg.xml`
2. Reset MySQL password if forgotten:
   - Windows: Use MySQL Workbench
   - Linux: `sudo mysql_secure_installation`

#### Issue: "No hibernate-core classes on classpath"
**Solution**:
```bash
mvn clean install -U
mvn dependency:tree
```

#### Issue: "Compilation error on Ticket.java"
**Solution**:
```bash
# Ensure you have Java 11+
java -version

# Rebuild project
mvn clean compile
```

#### Issue: "maven is not recognized as an internal or external command"
**Solution**: Add Maven to PATH environment variable
1. Check Maven installation: `echo %MAVEN_HOME%`
2. If not set, download Maven and set MAVEN_HOME
3. Add `%MAVEN_HOME%\bin` to PATH

### 10. File Structure Verification

Ensure your project has:

```
TicketHibernateHQL/
├── pom.xml                          ✓
├── .gitignore                       ✓
├── README.md                        ✓
├── QUICKSTART.md                    ✓
└── src/main/
    ├── java/com/klef/fsad/exam/
    │   ├── Ticket.java              ✓
    │   └── ClientDemo.java          ✓
    └── resources/
        └── hibernate.cfg.xml        ✓
```

### 11. Building JAR File

To create an executable JAR:

```bash
mvn clean package
```

This creates: `target/TicketHibernateHQL-1.0-SNAPSHOT.jar`

Run it with:
```bash
java -cp target/TicketHibernateHQL-1.0-SNAPSHOT.jar:target/dependency/* com.klef.fsad.exam.ClientDemo
```

### 12. Development Workflow

```bash
# Make changes to code

# Clean and compile
mvn clean compile

# Run tests
mvn test

# Run application
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"

# Commit to git
git add .
git commit -m "Your commit message"
git push
```

### 13. Important Notes

✓ Hibernate will automatically create the `tickets` table on first run  
✓ Modify `hbm2ddl.auto` in `hibernate.cfg.xml` to control table creation:
  - `create`: Drop and recreate table each run (development)
  - `update`: Update table schema (no data loss)
  - `validate`: Validate schema (production)
  - `none`: Do nothing (production)

✓ SQL queries are logged to console (see `hibernate.cfg.xml` for `show_sql`)

✓ All operations use transactions for data consistency

---

**Need Help?**
- Check MySQL is running
- Verify database credentials
- Run `mvn -X` for debug output
- Check `hibernate.cfg.xml` settings
- See README.md for detailed documentation

**Ready to Code?**
1. Make sure MySQL is running
2. Run with `mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"`
3. Select "1" to insert sample data
4. Select "5" to view all tickets
5. Try other options to explore HQL operations!
