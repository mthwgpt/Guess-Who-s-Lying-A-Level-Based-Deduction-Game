@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -encoding UTF-8 -d out -sourcepath src src\guesswholying\*.java || (pause & exit /b 1)
java -cp out guesswholying.Main %*
pause
