@echo off

REM Script para setup local do YouTube Music Player (Windows)

echo.
echo ==========================================
echo Setup - YouTube Music Player (Windows)
echo ==========================================
echo.

REM Verificar Docker
where docker >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [X] Docker nao esta instalado!
    echo Instale Docker em: https://www.docker.com/products/docker-desktop
    pause
    exit /b 1
)

where docker-compose >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo [X] Docker Compose nao esta instalado!
    pause
    exit /b 1
)

echo [OK] Docker encontrado
echo.

REM Iniciar containers
echo Iniciando PostgreSQL e Redis...
docker-compose up -d

echo Aguardando PostgreSQL ficar pronto...
timeout /t 5 /nobreak

echo.
echo ==========================================
echo [OK] Setup Completo!
echo ==========================================
echo.

echo Servicos rodando:
echo   - PostgreSQL: localhost:5432
echo   - Redis: localhost:6379
echo   - pgAdmin: http://localhost:5050
echo.

echo Credenciais PostgreSQL:
echo   Username: postgres
echo   Password: postgres
echo   Database: youtube_music
echo.

echo Proximos passos:
echo   1. cd backend
echo   2. gradlew.bat bootRun
echo.

echo A API estara disponivel em: http://localhost:8080
echo.

pause
