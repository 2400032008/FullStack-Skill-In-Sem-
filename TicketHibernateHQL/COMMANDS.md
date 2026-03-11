# QUICK COMMAND REFERENCE

## 🚀 PUSH TO GITHUB - FASTEST WAY

### For Windows Users:
```powershell
cd c:\FSAD\TicketHibernateHQL
push.bat
```

### For Linux/Mac Users:
```bash
cd ~/FSAD/TicketHibernateHQL
chmod +x push.sh
./push.sh
```

---

## 📝 MANUAL PUSH (If Scripts Don't Work)

### Step 1: Navigate to Project
```cmd
cd c:\FSAD\TicketHibernateHQL
```

### Step 2: Initialize & Configure Git
```bash
git init
git config user.name "Your Name"
git config user.email "your.email@github.com"
```

### Step 3: Stage All Files
```bash
git add .
```

### Step 4: Create Initial Commit
```bash
git commit -m "Initial commit: Hibernate HQL Ticket Management System with MySQL integration and HQL CRUD operations"
```

### Step 5: Set Main Branch
```bash
git branch -M main
```

### Step 6: Add Remote Repository
```bash
git remote add origin https://github.com/YOUR-USERNAME/TicketHibernateHQL.git
```
(Replace YOUR-USERNAME with your actual GitHub username)

### Step 7: Push to GitHub
```bash
git push -u origin main
```

---

## 🔧 BUILD & RUN COMMANDS

### Clean Install
```bash
mvn clean install
```

### Compile Only
```bash
mvn clean compile
```

### Run Application
```bash
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

### View Dependencies
```bash
mvn dependency:tree
```

### Package JAR
```bash
mvn clean package
```

---

## 📊 GIT COMMANDS

### Check Status
```bash
git status
```

### View Commit Log
```bash
git log --oneline
```

### View Remote URL
```bash
git remote -v
```

### Make Changes (After Initial Push)
```bash
git add .
git commit -m "Your change description"
git push origin main
```

### Create New Branch
```bash
git checkout -b feature/your-feature-name
git push origin feature/your-feature-name
```

---

## 🗄️ DATABASE COMMANDS

### Create Database
```sql
CREATE DATABASE fsadexam;
```

### Connect to Database
```bash
mysql -u root -p fsadexam
```

### View All Tickets
```sql
SELECT * FROM tickets;
```

### View Table Structure
```sql
DESC tickets;
```

### Delete All Tickets
```sql
DELETE FROM tickets;
```

---

## 📂 PROJECT PATHS

| Item | Path |
|------|------|
| Project Root | `c:\FSAD\TicketHibernateHQL` |
| Ticket.java | `src/main/java/com/klef/fsad/exam/Ticket.java` |
| ClientDemo.java | `src/main/java/com/klef/fsad/exam/ClientDemo.java` |
| Hibernate Config | `src/main/resources/hibernate.cfg.xml` |
| Maven Config | `pom.xml` |
| Documentation | `README.md`, `QUICKSTART.md`, etc. |

---

## 🌐 GITHUB URL FORMAT

Once pushed, your repository will be at:
```
https://github.com/YOUR-USERNAME/TicketHibernateHQL
```

To clone it elsewhere:
```bash
git clone https://github.com/YOUR-USERNAME/TicketHibernateHQL.git
```

---

## ⚠️ IMPORTANT NOTES

1. **Before Pushing**:
   - [ ] MySQL is running
   - [ ] Database 'fsadexam' exists
   - [ ] Maven build successful (`mvn clean install`)
   - [ ] Application runs without errors

2. **GitHub Setup**:
   - [ ] GitHub account created
   - [ ] Repository created at github.com/new
   - [ ] Repository URL copied
   - [ ] Ready to push

3. **Credentials**:
   - [ ] Use Personal Access Token (not password)
   - [ ] Token has 'repo' scope
   - [ ] Token stored securely

---

## 🎯 TROUBLESHOOTING QUICK FIX

| Problem | Fix |
|---------|-----|
| Git not found | Install Git from git-scm.com |
| Maven not found | Install Maven, add to PATH |
| Java not found | Install Java 11+, add to PATH |
| MySQL not found | Install MySQL 8.0+, add to PATH |
| Permission denied | Use Personal Access Token instead of password |
| Remote not configured | Run `git remote add origin <url>` |
| Nothing to commit | Make changes first, then `git add .` |

---

## 💡 USEFUL ONE-LINERS

### Full Build & Run
```bash
mvn clean install && mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

### Full Git Workflow
```bash
git add . && git commit -m "Update" && git push origin main
```

### View All Commits
```bash
git log --all --oneline --graph
```

### Count Lines of Code
```bash
find src -name "*.java" -exec wc -l {} + | tail -1
```

---

## 📞 NEED HELP?

1. Check **PROJECT_SUMMARY.md** - Overview of everything
2. Check **PUSH_TO_GITHUB.md** - Simple 5-step guide
3. Check **GITHUB_SETUP.md** - Detailed setup instructions
4. Check **QUICKSTART.md** - Quick setup guide
5. Check **README.md** - Full documentation

---

## ✅ SUCCESS CHECKLIST

After pushing, verify:
- [ ] Go to https://github.com/YOUR-USERNAME/TicketHibernateHQL
- [ ] See all files displayed
- [ ] See README.md content
- [ ] See commit message in history
- [ ] Clone URL available
- [ ] Can clone to another location

---

**You're all set! 🎉 Just run `push.bat` or `push.sh` to upload to GitHub!**
