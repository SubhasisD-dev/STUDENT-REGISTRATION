@echo off
echo Compiling Database Connection Test...
javac -cp ".;lib/*" TestDatabaseConnection.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b
)

echo Running Database Connection Test...
java -cp ".;lib/*" TestDatabaseConnection
pause