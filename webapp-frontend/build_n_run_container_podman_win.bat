@echo off
setlocal

REM Ejecutar desde la carpeta donde está este .bat
cd /d "%~dp0"


echo === Building image ===
podman build --no-cache -t demo-iberdrola-angular-frontend:latest .
if errorlevel 1 (
    echo ERROR: Podman Build could not compile image.
    exit /b 1
)

echo === Deploying container ===
podman run -d --name demo-iberdrola-angular-frontend -p 8082:80 demo-iberdrola-angular-frontend:latest
if errorlevel 1 (
    echo ERROR: Podman Run could not deploy container.
    exit /b 1
)

echo === Container deploying completed ===

endlocal