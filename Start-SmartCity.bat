@echo off
cd /d "%~dp0"
set PATH=%~dp0tools\apache-maven-3.9.9\bin;%PATH%
mvn compile exec:java
pause
