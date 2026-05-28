@echo off
echo Starting RMI Registry with Classpath...
cd Server
:: Передаємо реєстру jar-файл з інтерфейсами, щоб він міг десеріалізувати stub
set CLASSPATH=compute.jar
start "RMI-Registry" rmiregistry -J-Djava.rmi.server.useCodebaseOnly=false
cd ..