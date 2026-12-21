@echo off
setlocal

REM Ejecutar desde la carpeta donde está este .bat
cd /d "%~dp0"


echo === Building image ===
podman build --no-cache -t demo-iberdrola-backend-python:0.0.1 .
if errorlevel 1 (
    echo ERROR: Podman Build could not compile image.
    exit /b 1
)

echo === Deploying container ===
podman rm -f demo-iberdrola-backend-python 2>/dev/null || true
podman run -d --name demo-iberdrola-backend-python -p 8000:8000 --env-file .env demo-iberdrola-backend-python:0.0.1
if errorlevel 1 (
    echo ERROR: Podman Run could not deploy container.
    exit /b 1
)

echo === Container deploying completed ===

endlocal