# PUSH TO GitHub - SIMPLE 5-STEP GUIDE

## Prerequisites
- Git installed: https://git-scm.com/
- GitHub account: https://github.com/
- Repository created on GitHub (https://github.com/new)

---

## 5 Simple Steps

### Step 1: Go to Your Project Directory
**Windows (Command Prompt/PowerShell):**
```powershell
cd c:\FSAD\TicketHibernateHQL
```

**Linux/Mac (Terminal):**
```bash
cd ~/FSAD/TicketHibernateHQL
```

---

### Step 2: Initialize Git (First Time Only)
```bash
git init
```

---

### Step 3: Add All Files
```bash
git add .
```

---

### Step 4: Create Initial Commit
```bash
git commit -m "Initial commit: Hibernate HQL Ticket Management System - Maven project with HQL CRUD operations, entity mapping, and MySQL database integration"
```

---

### Step 5: Connect to GitHub and Push
Replace `YOUR-USERNAME` and `REPO-NAME` with your actual GitHub username and repository name:

```bash
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/REPO-NAME.git
git push -u origin main
```

---

## All Commands at Once

Copy and paste this entire block (Windows):
```powershell
cd c:\FSAD\TicketHibernateHQL
git init
git add .
git commit -m "Initial commit: Hibernate HQL Ticket Management System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/TicketHibernateHQL.git
git push -u origin main
```

Copy and paste this entire block (Linux/Mac):
```bash
cd ~/FSAD/TicketHibernateHQL
git init
git add .
git commit -m "Initial commit: Hibernate HQL Ticket Management System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/TicketHibernateHQL.git
git push -u origin main
```

---

## Using Helper Script

### Windows
```cmd
cd c:\FSAD\TicketHibernateHQL
push.bat
```

### Linux/Mac
```bash
cd ~/FSAD/TicketHibernateHQL
chmod +x push.sh
./push.sh
```

---

## Verify It Worked

1. Go to: `https://github.com/YOUR-USERNAME/TicketHibernateHQL`
2. You should see all your files
3. README.md will display automatically

---

## Later Updates

After you've pushed, use this to update:

```bash
# Make changes to your code

# Add changes
git add .

# Commit
git commit -m "Your change description"

# Push to GitHub
git push origin main
```

---

## Important Notes

⚠️ **Replace these with YOUR information:**
- `YOUR-USERNAME` → Your GitHub username
- `REPO-NAME` → Your repository name (typically `TicketHibernateHQL`)

⚠️ **Never include in git:**
- Database passwords (already in .gitignore)
- Personal access tokens
- Secret keys

---

## If You Get an Error

### "fatal: not a git repository"
→ You're not in the right directory. Check with: `pwd` (Mac/Linux) or `cd` (Windows)

### "Permission denied"
→ Your GitHub password/token is wrong. Use Personal Access Token instead

### "fatal: remote repository not found"
→ Check your GitHub username and repository name in the URL

### "Everything up-to-date"
→ No changes to commit. Make edits first!

---

## GitHub Personal Access Token (Recommended)

If password authentication fails:

1. Go to: https://github.com/settings/tokens
2. Click "Generate new token"
3. Select scopes: `repo`, `write:packages`
4. Copy the token
5. Use token as password when git asks

---

**That's it! Your project is now on GitHub! 🎉**
