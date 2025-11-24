$baseUri = "http://localhost:8080/api"

Write-Host "PRUEBA FINAL DE LA API" -ForegroundColor Cyan
Write-Host "======================================" -ForegroundColor Cyan

Write-Host "`n[1] Obtener todos los pilares" -ForegroundColor Yellow
$pilares = Invoke-RestMethod -Uri "$baseUri/pilares" -Method Get
Write-Host "Total: $($pilares.Count) pilares" -ForegroundColor Green

foreach ($p in $pilares) {
    Write-Host "  - ID $($p.id): $($p.nombre) (Estado: $($p.estado))" -ForegroundColor Cyan
}

Write-Host "`n[2] Obtener pilar por ID" -ForegroundColor Yellow
$pilar = Invoke-RestMethod -Uri "$baseUri/pilares/1" -Method Get
Write-Host "Pilar 1: $($pilar.nombre)" -ForegroundColor Green
Write-Host "  Posicion: ($($pilar.posX), $($pilar.posY))" -ForegroundColor Cyan
Write-Host "  Creado: $($pilar.createdAt)" -ForegroundColor Cyan

Write-Host "`n[3] Triangulacion" -ForegroundColor Yellow
$tri = Invoke-RestMethod -Uri "$baseUri/inteligencia/triangulacion" -Method Get
Write-Host "Muzan ubicado en: ($($tri.posiblePosicionMuzan.x), $($tri.posiblePosicionMuzan.y))" -ForegroundColor Green
Write-Host "Confianza: $(($tri.nivelConfianza * 100).ToString('F0'))%" -ForegroundColor Green

Write-Host "`n======================================" -ForegroundColor Cyan
Write-Host "PRUEBA EXITOSA" -ForegroundColor Green
Write-Host "======================================" -ForegroundColor Cyan
