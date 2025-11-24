@echo off
REM Script para compilar y ejecutar la API de Coordinacion Estrategica

setlocal enabledelayedexpansion

echo ========================================
echo Sistema de Coordinacion Estrategica
echo Castillo Infinito - API REST
echo ========================================
echo.

REM Verificar que Java está instalado
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java no está instalado o no está en el PATH
    pause
    exit /b 1
)

echo [✓] Java detectado
echo.

REM Si existen comandos Maven disponibles
if command /C mvn --version >nul 2>&1 (
    echo [✓] Maven detectado
    echo.
    echo Compilando proyecto...
    call mvn clean package -DskipTests
    
    if errorlevel 1 (
        echo ERROR: Falló la compilación
        pause
        exit /b 1
    )
    
    echo.
    echo [✓] Compilación exitosa
    echo.
    echo Iniciando aplicación...
    call mvn spring-boot:run
) else (
    echo [!] Maven no detectado en PATH
    echo.
    echo Por favor, realiza lo siguiente:
    echo 1. Instala Maven desde https://maven.apache.org/
    echo 2. Añade Maven al PATH de tu sistema
    echo 3. Ejecuta nuevamente este script
    echo.
    echo Alternativa: Ejecuta directamente desde IDE (IntelliJ, Eclipse, VS Code)
    pause
    exit /b 1
)

endlocal
