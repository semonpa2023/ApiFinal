@echo off
REM Script para ejecutar la API REST

echo.
echo ========================================
echo   Sistema de Coordinacion Estrategica
echo   Castillo Infinito - API REST
echo ========================================
echo.

REM Verificar que MySQL este corriendo
echo [1] Verifica que XAMPP este activo (Apache + MySQL)
echo.
pause

REM Ejecutar la aplicacion
echo [2] Iniciando aplicacion...
echo.

cd /d "C:\Users\Usuario\OneDrive\Escritorio\ApiCSFinal"
java -jar target\api-cs-final-1.0.0.jar

echo.
echo ========================================
echo La API estara disponible en:
echo http://localhost:8080
echo ========================================
echo.
pause
