# 📬 GUÍA: USAR POSTMAN CON LA API

## ¿Qué es Postman?

Postman es una herramienta visual para probar APIs REST sin escribir código. Te permite:
- ✅ Hacer solicitudes GET, POST, PUT, DELETE
- ✅ Ver respuestas en JSON formateado
- ✅ Guardar colecciones de requests
- ✅ Automatizar pruebas

---

## 📥 PASO 1: Descargar e Instalar Postman

1. Ve a: https://www.postman.com/downloads/
2. Descarga **Postman para Windows**
3. Ejecuta el instalador
4. Completa la instalación
5. Abre Postman

---

## 🔧 PASO 2: Crear Colección

1. En Postman, haz clic en **"New"** (arriba a la izquierda)
2. Selecciona **"Collection"**
3. Nombra la colección: **"API Castillo Infinito"**
4. Haz clic en **"Create"**

---

## 📍 PASO 3: Agregar Requests

### Request 1: GET - Obtener todos los Pilares

**Nombre:** `GET - Todos los Pilares`

**Configuración:**
- **Método:** GET
- **URL:** `http://localhost:8080/api/pilares`
- **Headers:** Ninguno requerido
- **Body:** Vacío

**Pasos:**
1. En la colección, haz clic en **"..."** → **"Add Request"**
2. Nombra: `GET - Todos los Pilares`
3. En el campo **URL**, pega: `http://localhost:8080/api/pilares`
4. Selecciona método: **GET**
5. Haz clic en **"Send"**

**Resultado esperado:**
```json
[
  {
    "id": 1,
    "nombre": "Pilar_del_Este",
    "posX": 13.5,
    "posY": 23.5,
    "estado": "Combatiendo",
    "createdAt": "2025-11-23T16:25:47",
    "updatedAt": "2025-11-23T16:25:47"
  },
  ...
]
```

---

### Request 2: GET - Obtener Pilar por ID

**Nombre:** `GET - Pilar por ID`

**Configuración:**
- **Método:** GET
- **URL:** `http://localhost:8080/api/pilares/1`

**Pasos:**
1. Crea nuevo request
2. URL: `http://localhost:8080/api/pilares/1`
3. Método: **GET**
4. Haz clic en **"Send"**

**Resultado esperado:**
```json
{
  "id": 1,
  "nombre": "Pilar_del_Este",
  "posX": 13.5,
  "posY": 23.5,
  "estado": "Combatiendo",
  "createdAt": "2025-11-23T16:25:47",
  "updatedAt": "2025-11-23T16:25:47"
}
```

---

### Request 3: POST - Crear un Pilar

**Nombre:** `POST - Crear Pilar`

**Configuración:**
- **Método:** POST
- **URL:** `http://localhost:8080/api/pilares`
- **Headers:** 
  - `Content-Type: application/json`
- **Body:** JSON crudo

**Pasos:**
1. Crea nuevo request
2. URL: `http://localhost:8080/api/pilares`
3. Método: **POST**
4. Ve a la pestaña **"Headers"**
   - Agrega: `Content-Type` = `application/json`
5. Ve a la pestaña **"Body"**
6. Selecciona **"raw"** → **"JSON"**
7. Pega este contenido:

```json
{
  "nombre": "Pilar_Test_Postman",
  "posX": 45.0,
  "posY": 55.0,
  "estado": "En guardia"
}
```

8. Haz clic en **"Send"**

**Resultado esperado:**
```json
{
  "id": 11,
  "nombre": "Pilar_Test_Postman",
  "posX": 45.0,
  "posY": 55.0,
  "estado": "En guardia",
  "createdAt": "2025-11-23T16:30:00",
  "updatedAt": "2025-11-23T16:30:00"
}
```

---

### Request 4: POST - Actualizar Posición

**Nombre:** `POST - Actualizar Posición`

**Configuración:**
- **Método:** POST
- **URL:** `http://localhost:8080/api/pilares/actualizar-posicion`
- **Headers:** `Content-Type: application/json`
- **Body:** JSON crudo

**Body:**
```json
{
  "pilarId": 1,
  "posX": 20.0,
  "posY": 30.0,
  "estado": "Herido"
}
```

**Resultado esperado:**
```json
{
  "mensaje": "Posición actualizada exitosamente.",
  "pilar": {
    "id": 1,
    "nombre": "Pilar_del_Este",
    "posX": 20.0,
    "posY": 30.0,
    "estado": "Herido",
    "createdAt": "2025-11-23T16:25:47",
    "updatedAt": "2025-11-23T16:30:05"
  }
}
```

---

### Request 5: POST - Crear Mensaje

**Nombre:** `POST - Crear Mensaje`

**Configuración:**
- **Método:** POST
- **URL:** `http://localhost:8080/api/mensajes`
- **Headers:** `Content-Type: application/json`
- **Body:** JSON crudo

**Body:**
```json
{
  "pilarId": 1,
  "contenidoFragmentado": "Alerta: Muzan se aproxima por el norte"
}
```

**Resultado esperado:**
```json
{
  "id": 3,
  "pilarId": 1,
  "contenidoFragmentado": "Alerta: Muzan se aproxima por el norte",
  "contenidoReconstruido": null,
  "timestamp": "2025-11-23T16:30:15"
}
```

---

### Request 6: GET - Obtener Mensaje

**Nombre:** `GET - Obtener Mensaje`

**Configuración:**
- **Método:** GET
- **URL:** `http://localhost:8080/api/mensajes/1`

**Resultado esperado:**
```json
{
  "id": 1,
  "pilarId": 2,
  "contenidoFragmentado": "Orden secreta: Infiltracion en la ciudad",
  "contenidoReconstruido": null,
  "timestamp": "2025-11-23T21:40:46"
}
```

---

### Request 7: PUT - Reconstruir Mensaje

**Nombre:** `PUT - Reconstruir Mensaje`

**Configuración:**
- **Método:** PUT
- **URL:** `http://localhost:8080/api/mensajes/1/reconstruir`
- **Headers:** `Content-Type: application/json`
- **Body:** JSON crudo

**Body:**
```json
{
  "contenidoReconstruido": "Orden desencriptada: Infiltrarse en la ciudad bajo cobertura nocturna"
}
```

**Resultado esperado:**
```json
{
  "id": 1,
  "pilarId": 2,
  "contenidoFragmentado": "Orden secreta: Infiltracion en la ciudad",
  "contenidoReconstruido": "Orden desencriptada: Infiltrarse en la ciudad bajo cobertura nocturna",
  "timestamp": "2025-11-23T21:40:46"
}
```

---

### Request 8: GET - Triangulación

**Nombre:** `GET - Triangulación`

**Configuración:**
- **Método:** GET
- **URL:** `http://localhost:8080/api/inteligencia/triangulacion`

**Resultado esperado:**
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

## 🎨 BONUS: Formateo en Postman

### Ver respuesta formateada

Después de hacer clic en **"Send"**, la respuesta aparece abajo. Postman la formatea automáticamente.

**Pestaña "Pretty":** Muestra JSON formateado (por defecto)
**Pestaña "Raw":** Muestra JSON sin formato
**Pestaña "Preview":** Vista previa HTML (si aplica)

### Copiar respuesta

1. Haz clic en los **"..."** en la respuesta
2. Selecciona **"Copy to clipboard"**

---

## 💾 Guardar Colección

1. En Postman, haz clic en **"Save"** en la colección
2. La colección se guarda automáticamente
3. Puedes exportarla:
   - Haz clic en **"..."** en la colección
   - Selecciona **"Export"**
   - Elige formato **"Collection v2.1"**
   - Guarda como `.json`

---

## 🔄 Variables de Entorno (Opcional)

Para no escribir siempre la URL completa:

1. En Postman, haz clic en **"Environments"** (izquierda)
2. Haz clic en **"Create New Environment"**
3. Nombra: `Local Development`
4. Agrega variable:
   - **Variable:** `base_url`
   - **Initial value:** `http://localhost:8080/api`
5. Haz clic en **"Save"**

**Luego en los requests, usa:**
```
{{base_url}}/pilares
{{base_url}}/pilares/1
{{base_url}}/mensajes
etc.
```

---

## 📋 Checklist Rápido

- ✅ Postman instalado
- ✅ Colección "API Castillo Infinito" creada
- ✅ 8 requests agregados
- ✅ API en ejecución en `http://localhost:8080`
- ✅ MySQL corriendo
- ✅ BD "apics" creada

**¡Listo para probar!** 🚀
