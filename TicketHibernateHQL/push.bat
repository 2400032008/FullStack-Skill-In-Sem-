@echo off
REM GitHub Push Helper Script - Windows
REM Simple script to help push Hibernate HQL project to GitHub

setlocal enabledelayedexpansion

echo ========================================
echo   GitHub Push Helper - Ticket HQL
echo ========================================
echo.

REM Check if git is installed
git --version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Git is not installed!
    echo Please install Git from https://git-scm.com/
    pause
    exit /b 1
)

REM Check if already a git repository
if not exist ".git" (
    echo.
    echo [Step 1] Initializing Git Repository...
    git init
    echo [OK] Git repository initialized
    echo.
)

REM Show current status
echo [Current Status]
echo.
git status
echo.

REM Check if remote is configured
git remote get-url origin >nul 2>&1
if errorlevel 1 (
    echo.
    echo [Step 2] Remote repository not configured
    set /p remote_url="Enter your GitHub repository URL: "
    git remote add origin !remote_url!
    echo [OK] Remote URL added: !remote_url!
    echo.
)

REM Stage and commit
:commit_menu
echo [Step 3] Choose action:
echo 1. Add all changes and commit
echo 2. View diff before committing
echo 3. Cancel
set /p action="Enter choice (1-3): "

if "!action!"=="1" goto do_commit
if "!action!"=="2" goto show_diff
if "!action!"=="3" goto cancel
echo Invalid choice
goto commit_menu

:show_diff
git diff HEAD
pause
goto commit_menu

:do_commit
echo.
set /p commit_msg="Enter commit message: "
if "!commit_msg!"=="" (
    set commit_msg=Update: Ticket Hibernate HQL Project
)

git add .
git commit -m "!commit_msg!"

if errorlevel 1 (
    echo ERROR: Commit failed!
    pause
    exit /b 1
)

:push_menu
echo.
echo [Step 4] Ready to push to GitHub
set /p confirm="Push to GitHub now? (y/n): "

if /i "!confirm!"=="y" goto do_push
if /i "!confirm!"=="n" goto cancel
goto push_menu

:do_push
git push -u origin main 2>&1
if errorlevel 1 (
    echo.
    echo ERROR: Push failed! Possible solutions:
    echo 1. Check internet connection
    echo 2. Verify GitHub credentials
    echo 3. Check repository URL is correct
    echo 4. Use Personal Access Token instead of password
    echo.
    set /p retry="Try again? (y/n): "
    if /i "!retry!"=="y" goto do_push
) else (
    echo.
    echo SUCCESS! Project pushed to GitHub!
    echo.
    git remote get-url origin >temp.txt
    set /p repo_url=<temp.txt
    del temp.txt
    echo Repository URL: !repo_url!
    echo.
)

goto end

:cancel
echo.
echo Operation cancelled.
goto end

:end
echo.
pause
exit /b 0
