@echo off
cd /d "%~dp0"
set "SRC=%USERPROFILE%\.guesswholying\leaderboard.csv"
if not exist "%SRC%" (echo No leaderboard yet. Play a game first. & pause & exit /b 1)

git pull --rebase --autostash || goto :fail

> leaderboard.csv echo Player,Score,LevelReached
type "%SRC%" >> leaderboard.csv

git add leaderboard.csv || goto :fail
git diff --cached --quiet -- leaderboard.csv && (echo No new records to commit. & goto :push)
git commit -m "Update leaderboard" -- leaderboard.csv || goto :fail

:push
git push || goto :fail
echo Leaderboard is up to date on GitHub.
pause
exit /b 0

:fail
echo Sync failed. Read the Git message above.
pause
exit /b 1
