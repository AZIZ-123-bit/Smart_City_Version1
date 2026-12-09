@echo off
cd /d "%~dp0"
powershell -Command "Invoke-WebRequest https://archive.apache.org/dist/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.zip -OutFile maven.zip; Expand-Archive maven.zip -DestinationPath tools -Force; Remove-Item maven.zip"
pause
