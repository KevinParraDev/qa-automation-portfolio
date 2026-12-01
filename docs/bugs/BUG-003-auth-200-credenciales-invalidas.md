# BUG-003 · Credenciales inválidas responden 200 en lugar de 401

| Campo | Valor |
|---|---|
| Sistema | Restful Booker API |
| Ambiente | `https://restful-booker.herokuapp.com` |
| Severidad | Media |
| Prioridad | Media |
| Tipo | Seguridad / contrato de API |

**Pasos para reproducir**
1. `POST /auth` con `{ "username": "admin", "password": "incorrecta" }`.

**Resultado esperado:** `401 Unauthorized`.
**Resultado obtenido:** `200 OK` con el cuerpo `{ "reason": "Bad credentials" }`.

**Impacto:** los clientes deben inspeccionar el cuerpo para detectar el error; los monitoreos por código HTTP no detectan intentos fallidos.

**Evidencia:** escenario `@bug` en `api-karate/src/test/java/booker/bugs/known-bugs.feature`.
