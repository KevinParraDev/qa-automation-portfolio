# Casos de prueba

Casos diseñados con técnicas formales. La columna **Automatizado** enlaza el escenario que lo cubre.

## API: Restful Booker

| ID | Técnica | Caso | Resultado esperado | Automatizado |
|---|---|---|---|---|
| API-01 | Partición válida | Autenticación con credenciales válidas | 200 + `token` | `auth.feature` |
| API-02 | Partición inválida | Clave incorrecta / usuario inexistente / campos vacíos | Sin token. Se esperaría 401 (ver BUG-003) | `auth.feature` |
| API-03 | Flujo CRUD | Crear reserva y consultarla por id | Los datos coinciden con lo enviado y con el esquema | `bookings.feature` |
| API-04 | Flujo CRUD | Actualización completa (PUT) con token | 200 y datos actualizados | `bookings.feature` |
| API-05 | Flujo CRUD | Actualización parcial (PATCH) con token | Solo cambia el campo enviado | `bookings.feature` |
| API-06 | Flujo CRUD | Eliminar y volver a consultar | La consulta posterior devuelve 404 | `bookings.feature` |
| API-07 | Seguridad | PUT sin token | 403 Forbidden | `bookings.feature` |
| API-08 | Partición inválida | Consultar un id inexistente | 404 Not Found | `bookings.feature` |
| API-09 | Data-driven | Crear reservas con distintos precios, depósito y necesidades | 200 y datos iguales a lo enviado | `bookings-data-driven.feature` |
| API-10 | Valores límite | Precio total 0 y 1 | Se acepta | `bookings-data-driven.feature` |
| API-11 | Tabla de decisión | Fecha de salida anterior a la de entrada | 400 Bad Request (ver BUG-002) | `known-bugs.feature` |

## Web: Swag Labs

| ID | Técnica | Caso | Resultado esperado | Automatizado |
|---|---|---|---|---|
| WEB-01 | Partición válida | Login con `standard_user` | Se muestra el catálogo "Products" | `login.feature` |
| WEB-02 | Partición inválida | Usuario bloqueado | Mensaje "locked out" | `login.feature` |
| WEB-03 | Partición inválida | Clave incorrecta | Mensaje "do not match" | `login.feature` |
| WEB-04 | Campos obligatorios | Usuario vacío / clave vacía | "Username is required" / "Password is required" | `login.feature` |
| WEB-05 | Flujo | Agregar 2 productos | El contador del carrito muestra 2 | `carrito.feature` |
| WEB-06 | Flujo | Quitar un producto | El carrito queda vacío | `carrito.feature` |
| WEB-07 | E2E | Compra completa | "Thank you for your order!" | `checkout.feature` |
| WEB-08 | Campos obligatorios | Checkout sin código postal | "Postal Code is required" | `checkout.feature` |
| WEB-09 | Tabla de decisión | Ordenar por nombre y por precio (4 criterios) | La lista queda ordenada según el criterio | `ordenamiento.feature` |
| WEB-10 | Adivinación de errores | Ordenar con `problem_user` | La lista se ordena (ver BUG-004) | `bugs-conocidos.feature` |

## Móvil: My Demo App (Android)

| ID | Técnica | Caso | Resultado esperado | Automatizado |
|---|---|---|---|---|
| MOB-01 | Partición válida | Login con `bod@example.com` | Vuelve al catálogo "Products" | `login.feature` |
| MOB-02 | Campos obligatorios | Usuario vacío | "Username is required" | `login.feature` |
| MOB-03 | Campos obligatorios | Clave vacía | "Password is required" | `login.feature` |
| MOB-04 | Flujo + gestos | Buscar un producto con scroll, subir la cantidad a 2 y agregarlo | El contador del carrito muestra 2 | `compra.feature` |
| MOB-05 | Interrupciones | Enviar la app a segundo plano y volver | El carrito conserva los productos | `compra.feature` |
| MOB-06 | E2E | Compra completa (envío, pago, revisión) | "Checkout Complete" | `compra.feature` |
