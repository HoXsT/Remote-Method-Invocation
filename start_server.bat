@echo off
echo Launching RMI Compute Server...
cd Server
java -Djava.security.manager=allow -cp compute.jar;. -Djava.rmi.server.codebase="file:/%cd%/../Client/" -Djava.rmi.server.hostname=localhost -Djava.security.policy=program.policy engine.ComputeEngine
cd ..