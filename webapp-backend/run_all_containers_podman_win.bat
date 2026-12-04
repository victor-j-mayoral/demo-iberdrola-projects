@echo off
setlocal

REM Ejecutar desde la carpeta donde está este .bat
cd /d "%~dp0"

echo === Compiling and building app ===
call mvnw.cmd clean package
if errorlevel 1 (
    echo ERROR: Maven could not complete compiling or building operations.
    exit /b 1
)

echo === Starting containers ===
podman compose -f docker-compose.yml up --build -d
if errorlevel 1 (
    echo ERROR: Podman Compose could not deploy containers.
    exit /b 1
)

echo === Containers deploying completed ===

endlocal