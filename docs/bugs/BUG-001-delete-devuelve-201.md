# BUG-001 · `DELETE /booking/{id}` responde 201 Created

| Campo | Valor |
|---|---|
| Sistema | Restful Booker API |
| Ambiente | `https://restful-booker.herokuapp.com` |
| Severidad | Baja |
| Prioridad | Baja |
| Tipo | Contrato de API / semántica HTTP |

**Precondición:** token válido obtenido en `POST /auth` y una reserva existente.

**Pasos para reproducir**
1. `POST /booking` con una reserva válida y guardar el `bookingid`.
2. `DELETE /booking/{bookingid}` con el header `Cookie: token=<token>`.

**Resultado esperado:** `200 OK` o `204 No Content`. `201 Created` solo aplica cuando se crea un recurso.
**Resultado obtenido:** `201 Created`.

**Impacto:** los clientes que validan el código de estado según el estándar pueden interpretar la respuesta como un error.

**Evidencia:** escenario `@bug` en `api-karate/src/test/java/booker/bugs/known-bugs.feature` y reporte de Karate.
