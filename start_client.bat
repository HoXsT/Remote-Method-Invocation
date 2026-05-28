@echo off
echo Running client task for 45 decimal positions...
cd Client
java -Djava.security.manager=allow -cp compute.jar;. -Djava.security.policy=program.policy client.ComputePi localhost 45
cd ..
pause