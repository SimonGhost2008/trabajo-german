# TiendaYa – API REST (Spring Boot + JPA + MySQL)

Backend para una tienda de barrio. Tiene **registro y login con contraseña encriptada (bcrypt)**,
**CRUD de productos**, base de datos con **JPA/Hibernate** y documentación con **Swagger**.

## 1. Qué necesitas instalado
- Java 17 (JDK)
- MySQL en marcha (puerto 3306)
- IntelliJ IDEA (o Eclipse / VS Code)
- Postman

## 2. Pasos para ejecutarlo
1. Abre la carpeta `tiendaya` en IntelliJ (**File > Open > pom.xml > Open as Project**) y espera a que Maven descargue las dependencias.
2. Abre el archivo `.env` (está en la raíz) y cambia `PON_AQUI_TU_CLAVE_DE_MYSQL` por la contraseña de tu MySQL. Si tu usuario no es `root`, cámbialo también.
3. Ejecuta la clase `TiendayaApplication` (botón verde ▶).
4. La base de datos `tiendaya` y las tablas `usuarios` y `productos` **se crean solas** (no tienes que hacer nada en MySQL).
5. Abre Swagger: <http://localhost:8080/swagger-ui.html>
6. En Postman: **Import** > `postman/TiendaYa.postman_collection.json`.

> Si IntelliJ no encuentra el `.env`, ve a *Run > Edit Configurations* y en **Working directory** pon la carpeta del proyecto.

## 3. Endpoints
| Método | Ruta | Qué hace |
|---|---|---|
| POST | `/api/auth/registro` | Registra un usuario (guarda la contraseña como hash) |
| POST | `/api/auth/login` | Inicia sesión (compara con `matches`) |
| GET | `/api/usuarios` | Lista usuarios (sin contraseñas) |
| GET | `/api/usuarios/{id}` | Un usuario por id |
| GET | `/api/productos` | Lista productos (`?categoria=bebidas` para filtrar) |
| GET | `/api/productos/{id}` | Un producto por id |
| POST | `/api/productos` | Crea un producto |
| PUT | `/api/productos/{id}` | Modifica un producto |
| DELETE | `/api/productos/{id}` | Elimina un producto |

## 4. Estructura de carpetas (capas)
```
com.example.tiendaya
├── controller   -> recibe la petición HTTP y llama al servicio (sin lógica de negocio)
├── service      -> lógica de negocio (validar, encriptar, reglas)
├── repository   -> acceso a la base de datos (JPA)
├── model        -> entidades @Entity = tablas
├── dto          -> datos que entran/salen de la API (sin contraseña)
└── config       -> configuración (BCrypt, Swagger)
```
Flujo de una petición: **Postman → Controller → Service → Repository → MySQL**

## 5. Cómo funciona la contraseña encriptada
- **Registro:** `passwordEncoder.encode("123456")` → se guarda algo como `$2a$10$e8I3Qf...` (60 caracteres).
- **Login:** `passwordEncoder.matches("123456", hashGuardado)` → `true` o `false`.
- El hash **no se puede revertir** y tiene **sal aleatoria**: dos usuarios con la misma contraseña tienen hashes distintos.
- La respuesta de la API nunca devuelve la contraseña (por eso existe `UsuarioResponse`).

## 6. Subir a GitHub
```bash
git init
git add .
git commit -m "Proyecto TiendaYa"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/tiendaya.git
git push -u origin main
```
El `.gitignore` ya excluye `.env` (tu contraseña no se sube). Sí se sube `.env.example`.

## 7. Problemas comunes
| Error | Solución |
|---|---|
| `Access denied for user 'root'` | La contraseña del `.env` está mal |
| `Communications link failure` | MySQL no está encendido |
| `Port 8080 already in use` | Cierra otra app en 8080 o cambia `server.port` |
| Swagger no abre | Revisa que la app arrancó sin errores y usa `/swagger-ui.html` |
