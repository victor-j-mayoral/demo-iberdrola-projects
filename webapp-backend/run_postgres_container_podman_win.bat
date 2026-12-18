@echo off
setlocal

REM Execute from inside .bat file is hosted
cd /d "%~dp0"

echo === Starting Postgres container ===
podman compose -f docker-compose.yml up -d --build --force-recreate db
if errorlevel 1 (
    echo ERROR: Podman Compose could not deploy Postgres container.
    exit /b 1
)

echo === Container Postgres deploying completed ===

endlocal