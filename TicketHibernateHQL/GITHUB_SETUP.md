# GitHub Setup & Deployment Guide

## Prerequisites

1. **Git installed** on your machine
   ```bash
   git --version
   ```

2. **GitHub account** created at https://github.com

3. **Git configured** with your credentials
   ```bash
   git config --global user.name "Your Name"
   git config --global user.email "your.email@github.com"
   ```

## Step-by-Step GitHub Deployment

### Step 1: Create a New Repository on GitHub

1. Go to https://github.com/new
2. Repository name: `TicketHibernateHQL`
3. Description: "Maven Hibernate project implementing HQL queries on Ticket entity"
4. Choose visibility: Public or Private
5. DO NOT initialize with README, .gitignore, or license
6. Click "Create repository"
7. Copy the repository URL (looks like: `https://github.com/YOUR-USERNAME/TicketHibernateHQL.git`)

### Step 2: Initialize Local Git Repository

Navigate to project directory and run these commands:

```bash
cd c:\FSAD\TicketHibernateHQL

# Initialize git repository
git init

# Add all files
git add .

# Create initial commit
git commit -m "Initial commit: Hibernate HQL Ticket Management System

- Entity class with JPA annotations
- HQL CRUD operations (Insert, Update, Select, Delete)
- MySQL database integration
- Interactive demo application"

# Rename branch to main (GitHub standard)
git branch -M main

# Add remote repository (replace with your repository URL)
git remote add origin https://github.com/YOUR-USERNAME/TicketHibernateHQL.git

# Push to GitHub
git push -u origin main
```

### Step 3: Verify on GitHub

1. Go to your repository URL: `https://github.com/YOUR-USERNAME/TicketHibernateHQL`
2. You should see all your files and commit history
3. README.md should display automatically

## For Windows Users - Using Command Prompt/PowerShell

```powershell
cd c:\FSAD\TicketHibernateHQL
git init
git add .
git commit -m "Initial commit: Hibernate HQL Ticket Management System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/TicketHibernateHQL.git
git push -u origin main
```

## For Linux/Mac Users - Using Terminal

```bash
cd ~/FSAD/TicketHibernateHQL
git init
git add .
git commit -m "Initial commit: Hibernate HQL Ticket Management System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/TicketHibernateHQL.git
git push -u origin main
```

## Automated Scripts

### Windows Batch Script (push.bat)

```batch
@echo off
echo Pushing TicketHibernateHQL to GitHub...
echo.

git status
echo.
set /p message="Enter commit message (or press Enter for default): "
if "%message%"=="" set message="Update: Hibernate HQL project changes"

git add .
git commit -m "%message%"
git push origin main

echo.
echo Push complete! Check your GitHub repository.
pause
```

### Linux/Mac Shell Script (push.sh)

```bash
#!/bin/bash
echo "Pushing TicketHibernateHQL to GitHub..."
echo ""

git status
echo ""
read -p "Enter commit message (or press Enter for default): " message
if [ -z "$message" ]; then
    message="Update: Hibernate HQL project changes"
fi

git add .
git commit -m "$message"
git push origin main

echo ""
echo "Push complete! Check your GitHub repository."
```

Save the above script as `push.sh` and make it executable:
```bash
chmod +x push.sh
./push.sh
```

## Subsequent Commits & Pushes

After initial upload, use these commands for future updates:

```bash
# Check status
git status

# Add specific files or all changes
git add .

# Commit changes
git commit -m "Your descriptive commit message"

# Push to GitHub
git push origin main
```

## Common Git Commands

| Command | Description |
|---------|-------------|
| `git status` | Show current status |
| `git add .` | Stage all files for commit |
| `git add filename` | Stage specific file |
| `git commit -m "message"` | Create commit with message |
| `git log` | View commit history |
| `git push origin main` | Push to GitHub |
| `git pull origin main` | Pull latest from GitHub |
| `git clone <url>` | Clone repository to local machine |
| `git branch` | List branches |
| `git checkout -b branch-name` | Create new branch |

## Branching Strategy

### Create Feature Branch
```bash
git checkout -b feature/add-logging
# Make changes...
git add .
git commit -m "Add logging functionality"
git push origin feature/add-logging
```

### Create Pull Request
1. Go to GitHub repository
2. Click "Compare & pull request"
3. Add description
4. Click "Create pull request"
5. Merge after review

## GitHub Pages (Optional)

Deploy JavaDoc documentation to GitHub Pages:

```bash
# Generate JavaDoc
mvn javadoc:javadoc

# Deploy to gh-pages branch (if configured)
mvn scm-publish:publish-scm
```

## Updating .gitignore

The project already has .gitignore, but ensure these are excluded:

```
target/                 # Maven build files
.idea/                  # IntelliJ
.vscode/               # VS Code settings
*.iml                  # IDE files
.DS_Store              # macOS files
*.class                # Compiled classes
*.jar                  # JAR files
*.log                  # Log files
*.db                   # Database files
node_modules/          # If using Node.js
```

## Troubleshooting

### "fatal: not a git repository"
```bash
git init
```

### "remote: Permission to user/repo denied to username"
- Check GitHub credentials
- Use Personal Access Token instead of password:
  - Go to GitHub Settings → Developer settings → Personal access tokens
  - Generate new token
  - Use token as password

### "fatal: The current branch main has no upstream branch"
```bash
git push -u origin main
```

### "Everything up-to-date"
- No changes to commit
- Make changes and try again

### SSH Key Setup (Alternative to HTTPS)

Generate SSH key:
```bash
ssh-keygen -t ed25519 -C "your.email@github.com"
```

Add to GitHub:
1. Go to GitHub Settings → SSH and GPG keys
2. Click "New SSH key"
3. Paste public key content
4. Save

Use SSH URL instead of HTTPS:
```bash
git remote add origin git@github.com:YOUR-USERNAME/TicketHibernateHQL.git
```

## GitHub Repository Features to Enable

1. **Readme**: Already included (README.md)
2. **Releases**: Create tagged releases from commits
3. **Issues tracker**: Report bugs and feature requests
4. **Projects**: Manage development workflow
5. **Discussions**: Community discussions
6. **GitHub Actions**: CI/CD automation

### Create Release

```bash
# Tag current commit
git tag v1.0.0 -m "Version 1.0.0 - Initial Release"

# Push tags
git push origin --tags
```

Then on GitHub → Releases → Create release from tag

## Recommended Commit Messages

```
# Format
[TYPE] Brief summary (50 chars max)

Detailed explanation if needed

# Types: feat, fix, docs, style, refactor, test, chore

# Examples
feat: Add dark mode feature
fix: Fix database connection timeout
docs: Update README with setup instructions
refactor: Improve HQL query methods
```

## Continuous Integration (Optional)

Create `.github/workflows/build.yml`:

```yaml
name: Maven Build

on: [push, pull_request]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 11
        uses: actions/setup-java@v2
        with:
          java-version: '11'
      - name: Build with Maven
        run: mvn clean install
```

## Conclusion

After running the initial git commands, your project will be on GitHub with:
- ✓ Full commit history
- ✓ All source files
- ✓ Configuration files
- ✓ Documentation
- ✓ Build scripts

Share repository URL: `https://github.com/YOUR-USERNAME/TicketHibernateHQL`

---

**Remember**: Replace `YOUR-USERNAME` with your actual GitHub username!
