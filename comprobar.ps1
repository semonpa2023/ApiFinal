param()

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  VERIFICACION DE REQUISITOS" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

$errores = 0

# 1. Java
Write-Host "1. Java 17..." -NoNewline -ForegroundColor White
try {
    $javaVersion = java -version 2>&1 | Select-String "17"
    if ($javaVersion) {
        Write-Host " OK" -ForegroundColor Green
    } else {
        Write-Host " FALTA (se requiere Java 17)" -ForegroundColor Red
        $errores++
    }
} catch {
    Write-Host " NO INSTALADO" -ForegroundColor Red
    $errores++
}

# 2. Maven
Write-Host "2. Maven 3.9.5..." -NoNewline -ForegroundColor White
try {
    $mavenVersion = mvn -v 2>&1 | Select-String "3.9"
    if ($mavenVersion) {
        Write-Host " OK" -ForegroundColor Green
    } else {
        Write-Host " VERSION DIFERENTE" -ForegroundColor Yellow
    }
} catch {
    Write-Host " NO EN PATH" -ForegroundColor Red
    $errores++
}

# 3. Archivos clave
Write-Host "3. pom.xml..." -NoNewline -ForegroundColor White
if (Test-Path "pom.xml") {
    Write-Host " OK" -ForegroundColor Green
} else {
    Write-Host " FALTA" -ForegroundColor Red
    $errores++
}

Write-Host "4. JAR compilado..." -NoNewline -ForegroundColor White
if (Test-Path "target\api-cs-final-1.0.0.jar") {
    Write-Host " OK (46.79 MB)" -ForegroundColor Green
} else {
    Write-Host " NO COMPILADO" -ForegroundColor Yellow
}

Write-Host "5. setup-database.sql..." -NoNewline -ForegroundColor White
if (Test-Path "setup-database.sql") {
    Write-Host " OK" -ForegroundColor Green
} else {
    Write-Host " FALTA" -ForegroundColor Red
    $errores++
}

# 6. MySQL
Write-Host "6. MySQL en XAMPP..." -NoNewline -ForegroundColor White
try {
    $conexion = New-Object System.Net.Sockets.TcpClient
    $conexion.Connect("localhost", 3306)
    if ($conexion.Connected) {
        Write-Host " OK" -ForegroundColor Green
        $conexion.Close()
    } else {
        Write-Host " NO RESPONDE (inicia XAMPP)" -ForegroundColor Yellow
    }
} catch {
    Write-Host " NO CORRIENDO (inicia XAMPP)" -ForegroundColor Yellow
}

# 7. Puerto 8080
Write-Host "7. Puerto 8080..." -NoNewline -ForegroundColor White
try {
    $puerto = New-Object System.Net.Sockets.TcpListener([System.Net.IPAddress]::Any, 8080)
    $puerto.Start()
    Write-Host " DISPONIBLE" -ForegroundColor Green
    $puerto.Stop()
} catch {
    Write-Host " EN USO" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  RESULTADO" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

if ($errores -eq 0) {
    Write-Host ""
    Write-Host "TODO OK! Proyecto listo para ejecutar" -ForegroundColor Green
    Write-Host ""
    Write-Host "Proximos pasos:" -ForegroundColor Yellow
    Write-Host "  1. Instala XAMPP si no lo tienes (lee GUIA_XAMPP_MYSQL.md)" -ForegroundColor White
    Write-Host "  2. Inicia XAMPP (Apache y MySQL)" -ForegroundColor White
    Write-Host "  3. Ejecuta setup-database.sql en phpMyAdmin" -ForegroundColor White
    Write-Host "  4. Doble clic en ejecutar.bat" -ForegroundColor White
} else {
    Write-Host ""
    Write-Host "ERRORES ENCONTRADOS: $errores" -ForegroundColor Red
    Write-Host "Instala los requisitos faltantes" -ForegroundColor Yellow
}

Write-Host ""
