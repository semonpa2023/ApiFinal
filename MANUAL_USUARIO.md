# 📘 MANUAL COMPLETO DEL USUARIO - API CASTILLO INFINITO

**Versión:** 1.0.0  
**Fecha:** Noviembre 23, 2025  
**Estado:** ✅ LISTO PARA PRODUCCIÓN

---

## 📑 TABLA DE CONTENIDOS

1. [Información General](#información-general)
2. [Requisitos Previos](#requisitos-previos)
3. [Instalación Paso a Paso](#instalación-paso-a-paso)
4. [Configuración de Base de Datos](#configuración-de-base-de-datos)
5. [Ejecución de la API](#ejecución-de-la-api)
6. [Uso de Endpoints](#uso-de-endpoints)
7. [Pruebas de Funcionamiento](#pruebas-de-funcionamiento)
8. [Solución de Problemas](#solución-de-problemas)
9. [Preguntas Frecuentes](#preguntas-frecuentes)

---

## 🏯 Información General

### ¿Qué es este proyecto?

Una API REST que gestiona la coordinación de los Pilares durante la batalla final contra Muzan Kibutsuji en el Castillo Infinito. El sistema permite:

- ✅ Registrar posiciones de Pilares
- ✅ Triangular ubicaciones de enemigos
- ✅ Crear y reconstruir mensajes tácticos encriptados
- ✅ Calcular estrategias de combate

### Arquitectura

**Arquitectura Hexagonal** con 4 capas:

```
┌─────────────────────────────────┐
│   PRESENTATION (Controllers)    │ ← REST API
├─────────────────────────────────┤
│   APPLICATION (Services)        │ ← Lógica de negocio
├─────────────────────────────────┤
│   DOMAIN (Models)               │ ← Entidades
├─────────────────────────────────┤
│   INFRASTRUCTURE (Persistence)  │ ← Base de datos
└─────────────────────────────────┘
```

### Tecnologías Utilizadas

| Componente | Versión |
|-----------|---------|
| Java | 17 LTS |
| Spring Boot | 3.3.0 |
| Maven | 3.9.5 |
| MySQL | 8.0+ |
| XAMPP | 3.3.0+ |

---

## ✅ Requisitos Previos

Antes de empezar, verifica que tengas:

### 1️⃣ Java 17 LTS

**Windows:**
```powershell
java -version
```

**Esperado:**
```
java version "17.0.12"
```

**Si no lo tienes:**
- Descarga desde: https://www.oracle.com/java/technologies/downloads/
- Selecciona: Windows x64 Installer
- Instala en: `C:\Program Files\Java\jdk-17`
- Reinicia la terminal

### 2️⃣ Maven 3.9.5 (Opcional si usas IDE)

**Windows:**
```powershell
mvn --version
```

**Esperado:**
```
Apache Maven 3.9.5
```

**Si no lo tienes:**
1. Descarga desde: https://maven.apache.org/download.cgi
2. Descarga: `apache-maven-3.9.5-bin.zip`
3. Descomprime en: `C:\Maven`
4. Añade al PATH:
   - Abre: Sistema → Variables de entorno
   - Nueva variable: `M2_HOME` = `C:\Maven\apache-maven-3.9.5`
   - Edita PATH: Añade `C:\Maven\apache-maven-3.9.5\bin`
5. Reinicia PowerShell

### 3️⃣ XAMPP (Apache + MySQL + phpMyAdmin)

**Descargar:**
1. Ve a: https://www.apachefriends.org/
2. Descarga: XAMPP para Windows
3. Ejecuta el instalador

**Instalación:**
1. Selecciona componentes:
   - ✅ Apache
   - ✅ MySQL
   - ✅ PHP
   - ✅ phpMyAdmin
2. Instala en: `C:\xampp` (por defecto)
3. Completa la instalación

---

## 🔧 Instalación Paso a Paso

### PASO 1: Iniciar XAMPP

1. Abre **XAMPP Control Panel**
   - Windows: Busca "XAMPP" en Inicio
   - O navega a: `C:\xampp\xampp-control.exe`

2. Inicia los servicios:
   - Haz clic en **"Start"** para **Apache**
   - Haz clic en **"Start"** para **MySQL**

**Resultado esperado:**
```
Apache: Running (en verde)
MySQL: Running (en verde)
```

**Puertos:**
- Apache: Puerto 80
- MySQL: Puerto 3306
- phpMyAdmin: http://localhost/phpmyadmin

### PASO 2: Crear la Base de Datos

#### Opción A: Interfaz gráfica (Recomendado)

1. Abre navegador: **http://localhost/phpmyadmin**
2. Haz clic en **"Bases de datos"**
3. En el campo, escribe: `apics`
4. Selecciona cotejamiento: **utf8mb4_unicode_ci**
5. Haz clic en **"Crear"**

#### Opción B: Ejecutar script SQL

1. En phpMyAdmin, haz clic en **"SQL"**
2. Abre y copia este contenido:

```sql
CREATE DATABASE IF NOT EXISTS apics 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE apics;

CREATE TABLE IF NOT EXISTS pilares (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    posx DOUBLE NOT NULL,
    posy DOUBLE NOT NULL,
    estado VARCHAR(50) DEFAULT 'En guardia',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_nombre (nombre)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS mensajes (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    pilar_id BIGINT NOT NULL,
    contenido_fragmentado TEXT NOT NULL,
    contenido_reconstruido TEXT,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (pilar_id) REFERENCES pilares(id) ON DELETE CASCADE,
    INDEX idx_pilar_id (pilar_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

3. Haz clic en **"Ejecutar"**

**Verificación:**
- En phpMyAdmin, lado izquierdo debe aparecer:
  ```
  apics
  ├── pilares
  └── mensajes
  ```

### PASO 3: Verificar proyecto

```powershell
cd "C:\Users\Usuario\OneDrive\Escritorio\ApiCSFinal"

# Ejecutar script de verificación
.\verificar-proyecto.ps1
```

**Resultado esperado:**
```
✅ Java 17 encontrado
✅ Maven 3.9.5 encontrado
✅ Archivos del proyecto OK
✅ JAR compilado encontrado
```

---

## 💾 Configuración de Base de Datos

### Archivo de configuración

**Ubicación:** `src/main/resources/application.properties`

**Contenido actual (por defecto):**

```properties
# Conexión a BD
spring.datasource.url=jdbc:mysql://localhost:3306/apics
spring.datasource.username=root
spring.datasource.password=

# Configuración JPA
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

# Puerto del servidor
server.port=8080
```

### Si necesitas cambiar credenciales

**Caso: MySQL con contraseña**

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/apics
spring.datasource.username=root
spring.datasource.password=tu_contraseña_aqui
```

**Caso: MySQL en otro host**

```properties
spring.datasource.url=jdbc:mysql://192.168.1.100:3306/apics
spring.datasource.username=usuario
spring.datasource.password=contraseña
```

**Caso: Cambiar puerto de la API**

```properties
server.port=8081
```

---

## ▶️ Ejecución de la API

### OPCIÓN A: Doble clic en `ejecutar.bat` (MÁS FÁCIL)

1. Navega a la carpeta del proyecto
2. Busca el archivo: `ejecutar.bat`
3. **Doble clic** en él
4. Se abrirá una ventana negra con la API

**Espera hasta ver:**
```
Started ApiCazdoresApplication in X seconds
```

### OPCIÓN B: Desde PowerShell

```powershell
cd "C:\Users\Usuario\OneDrive\Escritorio\ApiCSFinal"
java -jar target\api-cs-final-1.0.0.jar
```

### OPCIÓN C: Desde Terminal CMD

```cmd
cd C:\Users\Usuario\OneDrive\Escritorio\ApiCSFinal
java -jar target\api-cs-final-1.0.0.jar
```

### OPCIÓN D: Desde VS Code

1. Abre la carpeta del proyecto
2. Click en **"Run"** → **"Run Without Debugging"**
3. Selecciona `ApiCazdoresApplication`

### Verificación

Abre navegador y ve a:

```
http://localhost:8080/api/pilares
```

**Resultado esperado:**

```json
[]
```

(Lista vacía de pilares, o con datos si ya los creaste)

---

## 🔌 Uso de Endpoints

### Referencia rápida

| # | Método | Endpoint | Descripción |
|---|--------|----------|-------------|
| 1 | GET | `/api/pilares` | Obtener todos los pilares |
| 2 | GET | `/api/pilares/{id}` | Obtener pilar por ID |
| 3 | POST | `/api/pilares` | Crear un nuevo pilar |
| 4 | POST | `/api/pilares/actualizar-posicion` | Actualizar posición |
| 5 | POST | `/api/mensajes` | Crear mensaje |
| 6 | GET | `/api/mensajes/{id}` | Obtener mensaje |
| 7 | PUT | `/api/mensajes/{id}/reconstruir` | Reconstruir mensaje |
| 8 | GET | `/api/inteligencia/triangulacion` | Calcular triangulación |

### Ejemplos con PowerShell

#### 1. Crear un Pilar

```powershell
$body = @{
    nombre = "Pilar_del_Este"
    posX = 10.5
    posY = 20.3
    estado = "En guardia"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/pilares" `
    -Method Post `
    -Headers @{"Content-Type" = "application/json"} `
    -Body $body
```

**Respuesta:**
```json
{
  "id": 1,
  "nombre": "Pilar_del_Este",
  "posX": 10.5,
  "posY": 20.3,
  "estado": "En guardia",
  "createdAt": "2025-11-23T16:25:47",
  "updatedAt": "2025-11-23T16:25:47"
}
```

#### 2. Obtener todos los Pilares

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/pilares" -Method Get
```

#### 3. Obtener pilar por ID

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/pilares/1" -Method Get
```

#### 4. Actualizar Posición

```powershell
$body = @{
    pilarId = 1
    posX = 15.5
    posY = 25.3
    estado = "Combatiendo"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/pilares/actualizar-posicion" `
    -Method Post `
    -Headers @{"Content-Type" = "application/json"} `
    -Body $body
```

#### 5. Crear Mensaje

```powershell
$body = @{
    pilarId = 1
    contenidoFragmentado = "Mensaje secreto encriptado"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/mensajes" `
    -Method Post `
    -Headers @{"Content-Type" = "application/json"} `
    -Body $body
```

#### 6. Reconstruir Mensaje

```powershell
$body = @{
    contenidoReconstruido = "Mensaje desencriptado correctamente"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/mensajes/1/reconstruir" `
    -Method Put `
    -Headers @{"Content-Type" = "application/json"} `
    -Body $body
```

#### 7. Obtener Triangulación

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/inteligencia/triangulacion" -Method Get
```

**Respuesta:**
```json
{
  "posiblePosicionMuzan": {
    "x": 41.58,
    "y": 44.08
  },
  "nivelConfianza": 0.19,
  "descripcion": "Probabilidad baja. Requiere confirmación adicional."
}
```

---

## 🧪 Pruebas de Funcionamiento

### Script automático de pruebas

```powershell
# Ejecutar todas las pruebas automáticamente
.\test-endpoints-final.ps1
```

**Output esperado:**

```
=== PRUEBAS FINALES DE TODOS LOS ENDPOINTS ===

[PILARES]
1. GET /api/pilares
   PASSED - Total: 5 pilares

2. GET /api/pilares/1
   PASSED - Pilar_del_Este - Estado: Combatiendo

3. POST /api/pilares (crear)
   PASSED - Nuevo pilar ID: 10

4. POST /api/pilares/actualizar-posicion
   PASSED - Posicion actualizada a (51.0, 51.0)

[MENSAJES]
5. POST /api/mensajes
   PASSED - Mensaje ID: 3

6. GET /api/mensajes/{id}
   PASSED - Contenido: Mensaje secreto encriptado

7. PUT /api/mensajes/{id}/reconstruir
   PASSED - Mensaje reconstruido

[INTELIGENCIA]
8. GET /api/inteligencia/triangulacion
   PASSED - Muzan puede estar en: (41.58, 44.08)
   Nivel de confianza: 19.00%

=== RESUMEN ===
Estado: TODOS LOS ENDPOINTS FUNCIONAN CORRECTAMENTE
```

### Pruebas con Postman (Alternativa visual)

1. Descarga Postman: https://www.postman.com/downloads/
2. Crea una **Nueva Colección** llamada "API Castillo"
3. Crea requests para cada endpoint:

**GET /api/pilares**
```
URL: http://localhost:8080/api/pilares
Método: GET
```

**POST /api/pilares**
```
URL: http://localhost:8080/api/pilares
Método: POST
Body (JSON):
{
  "nombre": "Pilar_Test",
  "posX": 10,
  "posY": 20,
  "estado": "En guardia"
}
```

---

## ⚠️ Solución de Problemas

### ❌ Error: "Can't connect to MySQL server"

**Síntoma:** La API no inicia, dice que no puede conectar a MySQL

**Solución:**

1. Abre XAMPP Control Panel
2. Verifica que MySQL esté en "Running" (verde)
3. Si no está corriendo:
   - Haz clic en **"Start"** para MySQL
   - Espera 5 segundos
4. Reinicia la API

### ❌ Error: "Database 'apics' doesn't exist"

**Síntoma:** Error al conectar después de iniciar la API

**Solución:**

1. Abre phpMyAdmin: http://localhost/phpmyadmin
2. Crea la BD "apics" (ver sección [Configuración de Base de Datos](#configuración-de-base-de-datos))
3. Ejecuta el script SQL

### ❌ Error: "Puerto 8080 ya en uso"

**Síntoma:** La API no inicia, dice que puerto 8080 está en uso

**Soluciones:**

**Opción A: Cambiar puerto**

1. Edita: `src/main/resources/application.properties`
2. Cambia:
   ```
   server.port=8081
   ```
3. Recompila: `mvn clean package -q -DskipTests`
4. Ejecuta nuevamente

**Opción B: Liberar puerto**

```powershell
# Ver qué está usando el puerto 8080
netstat -ano | findstr ":8080"

# Matar el proceso (reemplaza XXXX con el PID)
taskkill /PID XXXX /F
```

### ❌ Error: "mvn no se reconoce"

**Síntoma:** Comando mvn no encontrado en PowerShell

**Solución:**

1. Instala Maven (ver [Requisitos Previos](#requisitos-previos))
2. Verifica PATH:
   ```powershell
   $env:Path -split ';'
   ```
3. Reinicia PowerShell después de instalar

### ❌ Error: "Java no se reconoce"

**Síntoma:** Comando java no encontrado

**Solución:**

1. Instala Java 17 (ver [Requisitos Previos](#requisitos-previos))
2. Verifica instalación:
   ```powershell
   java -version
   ```
3. Reinicia PowerShell

### ❌ Errores rojos en VS Code

**Síntoma:** El IDE muestra errores de Lombok y getters/setters

**Explicación:** Son falsos positivos del procesador de anotaciones en el IDE

**Solución:** Ignóralos, Maven compila perfecto:

```powershell
mvn clean package -q -DskipTests
```

Si compila sin errores, ¡está todo bien!

---

## ❓ Preguntas Frecuentes

### ¿Puedo usar la API en Windows/Linux/Mac?

**Sí**, la API funciona en cualquier SO:

- Windows: Sigue este manual
- Linux/Mac:
  ```bash
  java -jar target/api-cs-final-1.0.0.jar
  ```

### ¿Necesito MySQL de XAMPP o puedo usar otro?

**Puedes usar cualquier MySQL**, solo cambia `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://HOST:PUERTO/NOMBRE_BD
spring.datasource.username=USUARIO
spring.datasource.password=CONTRASEÑA
```

### ¿Cómo cambio el puerto de la API?

Edita `src/main/resources/application.properties`:

```properties
server.port=9090
```

Luego accede en: http://localhost:9090

### ¿Dónde veo los logs de la API?

Los logs aparecen en la ventana de ejecución:

- Si ejecutas con `ejecutar.bat`: En la ventana negra
- Si ejecutas con PowerShell: En la terminal
- Si usas IDE: En la pestaña "Console"

### ¿Cómo hago backup de la BD?

```powershell
# Desde PowerShell
mysqldump -u root apics > backup.sql

# Para restaurar
mysql -u root apics < backup.sql
```

### ¿Puedo usar Postman para las pruebas?

**Sí, totalmente recomendado:**

1. Descarga Postman
2. Crea colección "API Castillo"
3. Importa los endpoints desde la [Referencia rápida](#referencia-rápida)

### ¿Qué archivos puedo eliminar sin afectar la API?

**Puedes eliminar estos archivos de documentación:**
- `README.md` (opcional, este manual lo reemplaza)
- `ARQUITECTURA.md` (opcional)
- `FAQ.md` (reemplazado en este manual)
- `ejemplos-api.sh` (reemplazado en este manual)
- etc.

**NO elimines:**
- `pom.xml` (configuración)
- `src/` (código fuente)
- `target/` (binarios compilados)
- `application.properties` (configuración)

### ¿Cómo actualizo las dependencias?

```powershell
# Actualizar todas las dependencias
mvn versions:use-latest-versions

# Recompilar
mvn clean package -q -DskipTests
```

### ¿Puedo modificar la estructura de BD?

**Sí**, pero tienes dos opciones:

**Opción A: Cambios automáticos (Recomendado)**

1. Modifica las entidades Java (Pilar.java, Mensaje.java)
2. Recompila: `mvn clean package -q -DskipTests`
3. Ejecuta la API, Hibernate actualiza automáticamente la BD

**Opción B: SQL manual**

1. Ejecuta comandos SQL en phpMyAdmin
2. Actualiza las entidades Java
3. Recompila

### ¿Cómo agrego más endpoints?

1. Crea un método en el Service (`PilarService`, `MensajeService`)
2. Agrega un método en el Controller (`PilarController`, `MensajeController`)
3. Usa anotación `@GetMapping`, `@PostMapping`, etc.
4. Recompila: `mvn clean package -q -DskipTests`

---

## 📞 Soporte

### Si tienes problemas:

1. Revisa esta sección: [Solución de Problemas](#solución-de-problemas)
2. Busca en [Preguntas Frecuentes](#preguntas-frecuentes)
3. Verifica que:
   - ✅ Java 17 está instalado
   - ✅ Maven está en PATH
   - ✅ XAMPP está corriendo
   - ✅ MySQL está iniciado
   - ✅ BD "apics" existe

### Comandos de diagnóstico

```powershell
# Verificar Java
java -version

# Verificar Maven
mvn --version

# Verificar puerto 8080
netstat -ano | findstr ":8080"

# Verificar MySQL
netstat -ano | findstr ":3306"

# Ver procesos Java
Get-Process | Where-Object {$_.ProcessName -eq "java"}
```

---

## 🎉 ¡Felicidades!

Has completado la instalación y configuración. Ahora puedes:

✅ Crear Pilares  
✅ Registrar Mensajes  
✅ Calcular Triangulaciones  
✅ Probar todos los endpoints  

**¡La API está lista para la batalla!** 🏯
