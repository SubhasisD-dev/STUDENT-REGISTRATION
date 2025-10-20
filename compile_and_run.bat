@echo off
echo Compiling Student Registration Form...
javac -cp ".;lib/*" StudentRegistrationForm.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b
)

echo Running Student Registration Form...
java -cp ".;lib/*" StudentRegistrationForm
pause