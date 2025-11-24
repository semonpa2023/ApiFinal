# Script PowerShell para compilar y ejecutar la API
# Sistema de Coordinacion Estrategica - Castillo Infinito

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Sistema de Coordinacion Estrategica" -ForegroundColor Cyan
Write-Host "Castillo Infinito - API REST" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Verificar Java
try {
    $javaVersion = java -version 2>&1
    Write-Host "[✓] Java detectado" -ForegroundColor Green
    Write-Host $javaVersion[2] -ForegroundColor Gray
} catch {
    Write-Host "[✗] Java no está instalado" -ForegroundColor Red
    exit 1
}

Write-Host ""

# Verificar Maven
$mvnTest = mvn --version 2>&1
if ($LASTEXITCODE -eq 0) {
    Write-Host "[✓] Maven detectado" -ForegroundColor Green
    Write-Host ""
    
    Write-Host "Compilando proyecto..." -ForegroundColor Yellow
    mvn clean package -DskipTests
    
    if ($LASTEXITCODE -ne 0) {
        Write-Host "[✗] Falló la compilación" -ForegroundColor Red
        exit 1
    }
    
    Write-Host ""
    Write-Host "[✓] Compilación exitosa" -ForegroundColor Green
    Write-Host ""
    
    Write-Host "Iniciando aplicación..." -ForegroundColor Yellow
    Write-Host "La aplicación estará disponible en: http://localhost:8080" -ForegroundColor Cyan
    Write-Host ""
    
    mvn spring-boot:run
} else {
    Write-Host "[!] Maven no detectado en PATH" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Por favor, realiza lo siguiente:" -ForegroundColor White
    Write-Host "1. Descarga Maven desde: https://maven.apache.org/" -ForegroundColor Gray
    Write-Host "2. Descomprime en: C:\Maven" -ForegroundColor Gray
    Write-Host "3. Añade al PATH: C:\Maven\bin" -ForegroundColor Gray
    Write-Host "4. Abre una nueva terminal y ejecuta este script nuevamente" -ForegroundColor Gray
    Write-Host ""
    Write-Host "Alternativa: Usa tu IDE favorito (IntelliJ, Eclipse, VS Code)" -ForegroundColor Cyan
    exit 1
}
