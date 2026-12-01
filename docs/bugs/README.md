# Reportes de defectos

Cada defecto tiene un reporte en Markdown con el formato estándar (pasos, resultado esperado vs obtenido, evidencia,
severidad y prioridad) y un escenario automatizado con el tag `@bug` que **valida el comportamiento esperado**.
Ese escenario falla mientras el defecto exista y pasa solo cuando se corrija.

| ID | Sistema | Título | Severidad | Prioridad | Escenario |
|---|---|---|---|---|---|
| [BUG-001](BUG-001-delete-devuelve-201.md) | API | `DELETE /booking/{id}` responde 201 Created | Baja | Baja | `known-bugs.feature` |
| [BUG-002](BUG-002-fechas-invertidas.md) | API | Se acepta una reserva con fecha de salida anterior a la de entrada | Alta | Alta | `known-bugs.feature` |
| [BUG-003](BUG-003-auth-200-credenciales-invalidas.md) | API | Credenciales inválidas responden 200 en lugar de 401 | Media | Media | `known-bugs.feature` |
| [BUG-004](BUG-004-problem-user-no-ordena.md) | Web | Con `problem_user` el ordenamiento del catálogo no funciona | Media | Media | `bugs-conocidos.feature` |

> Restful Booker y Swag Labs son aplicaciones de práctica que **incluyen defectos a propósito** para entrenar a testers.
