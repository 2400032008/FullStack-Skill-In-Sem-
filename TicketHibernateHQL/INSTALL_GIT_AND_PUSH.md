# INSTALL GIT & PUSH TO GITHUB - COMPLETE GUIDE

## ⚠️ Status: Git Not Installed

Git needs to be installed on your computer to push to GitHub.

---

## Step 1: Install Git

### Windows Installation

1. **Download Git**:
   - Go to: https://git-scm.com/download/win
   - Click the download button (usually auto-detects your OS)

2. **Run Installer**:
   - Double-click the downloaded `.exe` file
   - Accept license agreement
   - Keep default installation settings
   - Finish installation

3. **Verify Installation**:
   - Open Command Prompt (Win + R, type `cmd`)
   - Type: `git --version`
   - Should show: `git version X.X.X`

### Linux Installation

**Ubuntu/Debian:**
```bash
sudo apt-get update
sudo apt-get install git
git --version
```

**Fedora/RHEL:**
```bash
sudo dnf install git
git --version
```

### Mac Installation

**Option 1: Homebrew (Recommended)**
```bash
brew install git
git --version
```

**Option 2: Download from**:
https://git-scm.com/download/mac

---

## Step 2: Configure Git (First Time Only)

After installing Git, run these commands:

```bash
git config --global user.name "Your Name"
git config --global user.email "your.email@github.com"
```

Verify:
```bash
git config --global user.name
git config --global user.email
```

---

## Step 3: Create GitHub Repository

1. Go to: https://github.com/new
2. **Repository name**: `TicketHibernateHQL`
3. **Description**: "Maven Hibernate project implementing HQL queries on Ticket entity"
4. Choose: **Public** or **Private**
5. ❌ Do NOT check "Initialize with README" (we have files already)
6. Click **"Create repository"**
7. **Copy the repository URL** (looks like: `https://github.com/YOUR-USERNAME/TicketHibernateHQL.git`)

---

## Step 4: Push Project to GitHub

### Quick Method (Recommended)

Save this file as `push-to-github.ps1` in your project directory and run it:

```powershell
cd c:\FSAD\TicketHibernateHQL

# Initialize Git
git init

# Configure Git
git config user.name "FSAD Student"
git config user.email "student@klef.edu"

# Add all files
git add .

# Commit
git commit -m "Initial commit: Hibernate HQL Ticket Management System with MySQL integration"

# Set main branch
git branch -M main

# Add remote (PASTE YOUR GITHUB URL HERE)
git remote add origin YOUR_GITHUB_REPO_URL_HERE

# Push to GitHub
git push -u origin main
```

### Manual Method (Step by Step)

**Step 1: Open Command Prompt/PowerShell**
```cmd
cd c:\FSAD\TicketHibernateHQL
```

**Step 2: Initialize Git**
```bash
git init
```

**Step 3: Configure Git**
```bash
git config user.name "FSAD Student"
git config user.email "student@klef.edu"
```

**Step 4: Add All Files**
```bash
git add .
```

**Step 5: Create Commit**
```bash
git commit -m "Initial commit: Hibernate HQL Ticket Management System with MySQL integration and HQL CRUD operations"
```

**Step 6: Set Main Branch**
```bash
git branch -M main
```

**Step 7: Add Remote Repository**
```bash
git remote add origin https://github.com/YOUR-USERNAME/TicketHibernateHQL.git
```
(Replace `YOUR-USERNAME` with your actual GitHub username)

**Step 8: Push to GitHub**
```bash
git push -u origin main
```

---

## Step 5: Verify on GitHub

1. Go to: `https://github.com/YOUR-USERNAME/TicketHibernateHQL`
2. You should see:
   - ✓ All your files
   - ✓ README.md displayed
   - ✓ Complete file tree
   - ✓ Commit history

---

## Complete Single Block (Copy & Paste All at Once)

Replace `YOUR-USERNAME` with your GitHub username in the URL below:

```powershell
cd c:\FSAD\TicketHibernateHQL
git init
git config user.name "FSAD Student"
git config user.email "student@klef.edu"
git add .
git commit -m "Initial commit: Hibernate HQL Ticket Management System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/TicketHibernateHQL.git
git push -u origin main
```

---

## Troubleshooting

### Error: "git is not recognized"
**Solution**: Git is not installed or not in PATH
1. Restart Command Prompt/Terminal after installation
2. Reinstall Git, ensure PATH is selected during installation

### Error: "Permission denied"
**Solution**: GitHub credentials error
1. Use Personal Access Token instead of password
2. Create token at: https://github.com/settings/tokens
3. When prompted for password, paste the token

### Error: "fatal: remote already exists"
**Solution**: Remote is already configured
```bash
git remote remove origin
git remote add origin YOUR_NEW_URL
```

### Error: "fatal: not a git repository"
**Solution**: You're not in the project directory
```bash
cd c:\FSAD\TicketHibernateHQL
git init
```

---

## After First Push - Future Updates

Once pushed, use this to update:

```bash
git add .
git commit -m "Your change description"
git push origin main
```

---

## Need Help?

1. Install Git: https://git-scm.com/
2. Create GitHub account: https://github.com/join
3. Contact GitHub support: https://github.com/support

---

**Next Steps**:
1. ✓ Install Git
2. ✓ Create GitHub repository
3. ✓ Run the commands above
4. ✓ Verify on GitHub

You're ready to go! 🚀
