
## ✅ 1️⃣ Crear un producto

**Método:** `POST`  
**Endpoint:**
```
POST /api/aplicacionapirest
```

**Body (JSON):**
```json
{
  "name": "Laptop",
  "description": "Laptop gamer",
  "price": 3500
}
```

**Respuesta esperada:**
- `201 Created`
- Retorna el producto creado en formato JSON

---

## ✅ 2️⃣ Listar todos los productos

**Método:** `GET`  
**Endpoint:**
```
GET /api/aplicacionapirest
```

**Respuesta esperada:**
- `200 OK`
- Lista de productos en formato JSON

---

## ✅ 3️⃣ Consultar un producto por ID

**Método:** `GET`  
**Endpoint:**
```
GET /api/aplicacionapirest/{id}
```

**Ejemplo:**
```
GET /api/aplicacionapirest/1
```

**Respuesta esperada:**
- `200 OK` si existe
- `404 Not Found` si no existe

---

## ✅ 4️⃣ Actualizar un producto

**Método:** `PUT`  
**Endpoint:**
```
PUT /api/aplicacionapirest/{id}
```

**Ejemplo:**
```
PUT /api/aplicacionapirest/1
```

**Body (JSON):**
```json
{
  "name": "Laptop Actualizada",
  "description": "Nueva descripción",
  "price": 4000
}
```

**Respuesta esperada:**
- `200 OK` si se actualiza correctamente
- `404 Not Found` si el ID no existe

---

## ✅ 5️⃣ Eliminar un producto

**Método:** `DELETE`  
**Endpoint:**
```
DELETE /api/aplicacionapirest/{id}
```

**Ejemplo:**
```
DELETE /api/aplicacionapirest/1
```

**Respuesta esperada:**
- `204 No Content` si se elimina correctamente
- `404 Not Found` si el ID no existe
