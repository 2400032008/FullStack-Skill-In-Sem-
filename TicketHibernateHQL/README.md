# Ticket Hibernate HQL Project

A Maven-based Hibernate project implementing Hibernate Query Language (HQL) operations on a Ticket entity class.

## Project Overview

This project demonstrates:
- **Entity Mapping**: Ticket entity class with properties (ID, Name, Date, Status, Priority, Category, AssignedTo)
- **HQL Operations**: 
  - INSERT: Adding new ticket records using persistent objects
  - UPDATE: Modifying ticket fields (Name, Status) by ID using HQL with positional parameters
  - SELECT: Retrieving tickets with various filters
  - DELETE: Removing tickets from database
- **Database**: MySQL (fsadexam)
- **Package**: com.klef.fsad.exam

## Project Structure

```
TicketHibernateHQL/
├── pom.xml                          # Maven configuration
├── README.md                        # This file
├── .gitignore                       # Git ignore file
└── src/
    └── main/
        ├── java/
        │   └── com/klef/fsad/exam/
        │       ├── Ticket.java      # Entity class
        │       └── ClientDemo.java   # Demo application
        └── resources/
            └── hibernate.cfg.xml    # Hibernate configuration
```

## Prerequisites

- Java 11 or higher
- MySQL Server 8.0+
- Maven 3.6+
- IDE (VS Code, IntelliJ IDEA, or Eclipse)

## Installation & Setup

### 1. Clone or Download the Project

```bash
git clone <repository-url>
cd TicketHibernateHQL
```

### 2. Create MySQL Database

Open MySQL and run:

```sql
CREATE DATABASE IF NOT EXISTS fsadexam;
USE fsadexam;
```

### 3. Configure Database Connection

Edit `src/main/resources/hibernate.cfg.xml` and update:

```xml
<property name="connection.url">jdbc:mysql://localhost:3306/fsadexam?createDatabaseIfNotExist=true&serverTimezone=UTC</property>
<property name="connection.username">root</property>
<property name="connection.password">your_password_here</property>
```

### 4. Install Dependencies

```bash
mvn clean install
```

This will download all required Hibernate and MySQL dependencies.

## Running the Application

### Using Maven

```bash
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

### Using VS Code

1. Open project in VS Code
2. Install "Extension Pack for Java" by Microsoft
3. Open `ClientDemo.java`
4. Click "Run" button (▶) on the main method
5. Or press `Ctrl+F5`

### Running from IDE

1. Right-click on `ClientDemo.java`
2. Select "Run As" → "Java Application"

## Features & Operations

### Menu Options

1. **Insert Sample Tickets**: Load predefined ticket records
2. **Insert New Ticket**: Add a custom ticket with user input
3. **Update Ticket Name by ID**: Modify ticket name using HQL
4. **Update Ticket Status by ID**: Change ticket status using HQL
5. **Display All Tickets**: View all tickets in database
6. **Delete Ticket by ID**: Remove a ticket record
7. **Search Tickets by Status**: Find tickets by specific status
8. **Exit**: Close the application

### HQL Queries Used

#### Insert (Persistent Object)
```java
Ticket ticket = new Ticket(name, description, new Date(), status, priority, category, assignedTo);
session.save(ticket);
```

#### Update with Positional Parameters
```java
String hqlUpdate = "UPDATE Ticket SET name = ?1 WHERE ticketId = ?2";
Query query = session.createQuery(hqlUpdate);
query.setParameter(1, newName);
query.setParameter(2, ticketId);
query.executeUpdate();
```

```java
String hqlUpdate = "UPDATE Ticket SET status = ?1, updatedDate = ?2 WHERE ticketId = ?3";
Query query = session.createQuery(hqlUpdate);
query.setParameter(1, newStatus);
query.setParameter(2, new Date());
query.setParameter(3, ticketId);
query.executeUpdate();
```

#### Select
```java
String hqlSelect = "FROM Ticket ORDER BY ticketId DESC";
Query query = session.createQuery(hqlSelect);
List<Ticket> tickets = query.getResultList();
```

#### Delete
```java
String hqlDelete = "DELETE FROM Ticket WHERE ticketId = ?1";
Query query = session.createQuery(hqlDelete);
query.setParameter(1, ticketId);
query.executeUpdate();
```

## Database Schema

The application automatically creates the `tickets` table with columns:

| Column | Type | Description |
|--------|------|-------------|
| ticket_id | INT (Primary Key) | Unique ticket identifier |
| ticket_name | VARCHAR(100) | Ticket title |
| description | VARCHAR(500) | Ticket description |
| created_date | TIMESTAMP | Creation timestamp |
| updated_date | TIMESTAMP | Last update timestamp |
| status | VARCHAR(50) | Ticket status |
| priority | VARCHAR(20) | Priority level |
| category | VARCHAR(50) | Ticket category |
| assigned_to | VARCHAR(100) | Assigned person |

## Ticket Properties

- **Status**: OPEN, IN_PROGRESS, CLOSED
- **Priority**: LOW, MEDIUM, HIGH, CRITICAL
- **Category**: BUG, FEATURE, ENHANCEMENT, OTHER

## Dependencies

- **Hibernate Core**: 5.6.14.Final
- **MySQL Connector**: 8.0.33
- **SLF4J**: 1.7.36
- **JUnit**: 4.13.2

## Troubleshooting

### Connection Error: "Access denied for user 'root'@'localhost'"
- Update MySQL password in `hibernate.cfg.xml`
- Ensure MySQL server is running

### "No appropriate protocol (protocol is disabled or cipher suites are inappropriate)"
- Update MySQL Connector to latest version
- Ensure SSL/TLS settings match your MySQL configuration

### "Table 'fsadexam.tickets' doesn't exist"
- Ensure `hbm2ddl.auto` is set to `update` in `hibernate.cfg.xml`
- Restart the application to auto-create tables

### Maven dependency issues
```bash
mvn clean install -U
```

## Git Repository Setup

### Initialize Git Repository

```bash
cd TicketHibernateHQL
git init
git add .
git commit -m "Initial commit: Hibernate HQL project setup"
git branch -M main
```

### Add Remote Repository

```bash
git remote add origin https://github.com/your-username/TicketHibernateHQL.git
git push -u origin main
```

### Subsequent Commits

```bash
git add .
git commit -m "Your commit message"
git push
```

## Example Usage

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
Enter your choice: 1

✓ Sample tickets inserted successfully!

Enter your choice: 5

========== ALL TICKETS ==========
Ticket{ticketId=1, name='Login Page Issue', ...}
Ticket{ticketId=2, name='Database Connection Error', ...}
...
================================
```

## Code Structure

### Ticket.java (Entity Class)
- Annotated with `@Entity` and `@Table`
- Properties with `@Column` annotations
- Constructors and getters/setters
- Implements `Serializable`

### ClientDemo.java (Demo Application)
- Static SessionFactory initialization
- Menu-driven interface
- All HQL CRUD operations
- Exception handling and transaction management

## Learning Objectives

✓ Set up a Maven project with Hibernate dependencies  
✓ Configure Hibernate with MySQL database  
✓ Create entity classes with JPA annotations  
✓ Implement HQL INSERT with persistent objects  
✓ Implement HQL UPDATE queries with positional parameters  
✓ Implement HQL SELECT and DELETE queries  
✓ Handle transactions and error management  
✓ Use Scanner for user input and interactive menu  

## Author

Your Name - KLEF FSAD Exam Project

## License

This project is for educational purposes.

---

**Note**: Update database credentials in `hibernate.cfg.xml` before running!
