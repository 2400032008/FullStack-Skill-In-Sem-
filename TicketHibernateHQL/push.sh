#!/bin/bash
# GitHub Push Helper Script - Linux/Mac
# Simple script to help push Hibernate HQL project to GitHub

echo "========================================"
echo "   GitHub Push Helper - Ticket HQL"
echo "========================================"
echo ""

# Check if git is installed
if ! command -v git &> /dev/null
then
    echo "ERROR: Git is not installed!"
    echo "Please install Git from https://git-scm.com/"
    exit 1
fi

# Check if already a git repository
if [ ! -d ".git" ]; then
    echo ""
    echo "[Step 1] Initializing Git Repository..."
    git init
    echo "[OK] Git repository initialized"
    echo ""
fi

# Show current status
echo "[Current Status]"
echo ""
git status
echo ""

# Check if remote is configured
if ! git remote get-url origin &> /dev/null 2>&1
then
    echo ""
    echo "[Step 2] Remote repository not configured"
    read -p "Enter your GitHub repository URL: " remote_url
    git remote add origin "$remote_url"
    echo "[OK] Remote URL added: $remote_url"
    echo ""
fi

# Main menu
while true
do
    echo "[Step 3] Choose action:"
    echo "1. Add all changes and commit"
    echo "2. View diff before committing"
    echo "3. Cancel"
    read -p "Enter choice (1-3): " action
    
    case $action in
        1) break ;;
        2) git diff HEAD; read -p "Press Enter to continue..." ;;
        3) echo ""; echo "Operation cancelled."; exit 0 ;;
        *) echo "Invalid choice" ;;
    esac
done

echo ""
read -p "Enter commit message (or press Enter for default): " commit_msg
if [ -z "$commit_msg" ]; then
    commit_msg="Update: Ticket Hibernate HQL Project"
fi

echo ""
echo "[Staging and committing...]"
git add .
git commit -m "$commit_msg"

if [ $? -ne 0 ]; then
    echo "ERROR: Commit failed!"
    exit 1
fi

# Push confirmation
echo ""
echo "[Step 4] Ready to push to GitHub"
read -p "Push to GitHub now? (y/n): " confirm

if [ "$confirm" != "y" ] && [ "$confirm" != "Y" ]; then
    echo ""
    echo "Push cancelled."
    exit 0
fi

echo ""
echo "[Pushing to GitHub...]"
git push -u origin main

if [ $? -eq 0 ]; then
    echo ""
    echo "SUCCESS! Project pushed to GitHub!"
    echo ""
    repo_url=$(git remote get-url origin)
    echo "Repository URL: $repo_url"
    echo ""
else
    echo ""
    echo "ERROR: Push failed! Possible solutions:"
    echo "1. Check internet connection"
    echo "2. Verify GitHub credentials"
    echo "3. Check repository URL is correct"
    echo "4. Use Personal Access Token instead of password"
    echo ""
    read -p "Try again? (y/n): " retry
    if [ "$retry" = "y" ] || [ "$retry" = "Y" ]; then
        git push -u origin main
    fi
fi

echo ""
exit 0
