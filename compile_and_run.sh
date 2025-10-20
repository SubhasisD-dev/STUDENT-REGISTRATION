#!/bin/bash
echo "Compiling Student Registration Form..."
javac -cp ".:lib/*" StudentRegistrationForm.java
if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    read -p "Press Enter to continue..."
    exit 1
fi

echo "Running Student Registration Form..."
java -cp ".:lib/*" StudentRegistrationForm
read -p "Press Enter to continue..."