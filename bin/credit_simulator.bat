@echo off
cd /d "%~dp0"
cd ..
java -jar target/credit-simulator.jar %*
pause