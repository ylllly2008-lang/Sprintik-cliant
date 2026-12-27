@echo off
where gradle >nul 2>nul
if %errorlevel% neq 0 (
    echo Gradle not found in PATH. Install Gradle 8.13+ or open build.gradle in IntelliJ IDEA.
    pause
    exit /b 1
)
gradle wrapper --gradle-version 8.13
call gradlew.bat build
echo.
echo Done! Copy build\libs\sprintikclient-1.0.0.jar to .minecraft\mods\
pause
