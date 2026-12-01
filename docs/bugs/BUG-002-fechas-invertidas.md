# BUG-002 · Se acepta una reserva con fecha de salida anterior a la de entrada

| Campo | Valor |
|---|---|
| Sistema | Restful Booker API |
| Ambiente | `https://restful-booker.herokuapp.com` |
| Severidad | Alta |
| Prioridad | Alta |
| Tipo | Validación de reglas de negocio |

**Pasos para reproducir**
1. `POST /booking` con `"checkin": "2027-01-15"` y `"checkout": "2027-01-10"`.

**Resultado esperado:** `400 Bad Request` con un mensaje de validación.
**Resultado obtenido:** la reserva se crea (`200 OK`) con fechas imposibles.

**Impacto:** datos inconsistentes en el sistema; reportes de ocupación y facturación incorrectos.

**Técnica que lo encontró:** tabla de decisión sobre la relación entre fechas.

**Evidencia:** escenario `@bug` en `api-karate/src/test/java/booker/bugs/known-bugs.feature`.
