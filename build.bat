@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -d out src\guesswholying\*.java && echo Built into out\
