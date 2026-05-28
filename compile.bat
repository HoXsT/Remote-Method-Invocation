@echo off
echo 1. Compilation of interfaces and JAR creation
javac src\compute\*.java
jar cvf compute.jar -C src compute

echo 2. Distributing files to simulated Server
mkdir Server\engine 2>nul
copy compute.jar Server\ >nul
copy src\engine\ComputeEngine.java Server\engine\ >nul
cd Server
javac -cp compute.jar engine\ComputeEngine.java
cd ..

echo 3. Distributing files to simulated Client
mkdir Client\client 2>nul
copy compute.jar Client\ >nul
copy src\client\*.java Client\client\ >nul
cd Client
javac -cp compute.jar client\*.java
cd ..

echo 4. Copying security policy documents
copy program.policy Server\ >nul
copy program.policy Client\ >nul

echo Compilation and deployment built successfully!
pause