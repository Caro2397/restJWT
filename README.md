# restJWT

API REST de práctica con Spring Boot que protege un endpoint con un token JWT.

## Cómo funciona

1. Envías tu usuario y contraseña a `/login`.
2. Si son correctos, la API responde con un token JWT firmado (HS256) que dura 1 hora.
3. Envías ese token en la cabecera `Authorization` al llamar a `/saludo`.
4. La API verifica la firma y la fecha de expiración. Si todo está bien, responde con el saludo; si no, devuelve `401`.

| Método | Ruta | ¿Necesita token? | Respuesta |
|--------|------|------------------|-----------|
| POST | `/login` | No | El token JWT |
| GET | `/saludo` | Sí | `Hola mundo, admin` |

Archivos principales, en `src/main/java/com/caro/recuperardocientospesitos/`:

- `Seguridad.java`: qué rutas piden token, y cómo se firma y se verifica.
- `LoginController.java`: revisa el usuario y crea el token.
- `HolaCotroller.java`: el endpoint protegido `/saludo`.

## Cómo levantarlo

Necesitas Java 21. Gradle no hace falta instalarlo, ya viene incluido (`gradlew`).

```bash
git clone https://github.com/Caro2397/restJWT.git
cd restJWT
./gradlew bootRun
```

En Windows usa `gradlew.bat bootRun`.

La API queda en `http://localhost:8080`. Para detenerla, presiona `Ctrl + C`.

Si el puerto 8080 está ocupado, usa otro y cámbialo también en los comandos de abajo:

```bash
./gradlew bootRun --args='--server.port=8081'
```

## Cómo probarlo

Con la API levantada, abre otra terminal (los comandos son para bash).

### 1. Obtener el token (POST `/login`)

```bash
curl -X POST http://localhost:8080/login -d "usuario=admin" -d "contrasena=admin"
```

Para guardarlo en una variable y no tener que copiarlo:

```bash
TOKEN=$(curl -s -X POST http://localhost:8080/login -d "usuario=admin" -d "contrasena=admin")
echo "$TOKEN"
```

### 2. Llamar a `/saludo` con el token (GET)

```bash
curl http://localhost:8080/saludo -H "Authorization: Bearer $TOKEN"
```

Respuesta:

```
Hola mundo, admin
```

### 3. Comprobar que sin token no deja pasar

```bash
curl -i http://localhost:8080/saludo
```

Responde `401`.

## Decodificar el token

Pega el token en <https://jwt.io> para ver su contenido:

```json
{
  "sub": "admin",
  "exp": 1798038399
}
```

- `sub`: el usuario.
- `exp`: cuándo expira, en segundos desde 1970.

El contenido de un JWT **no está cifrado**: cualquiera que tenga el token puede leerlo. La firma solo impide modificarlo. No pongas datos secretos dentro, ni pegues tokens de aplicaciones reales en páginas web.

## Aviso

Es un proyecto de práctica: la clave de firma y el usuario `admin/admin` están escritos en el código. No los uses en una aplicación real.
