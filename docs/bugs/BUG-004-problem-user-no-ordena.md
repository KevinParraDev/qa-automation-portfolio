# BUG-004 · Con `problem_user` el ordenamiento del catálogo no funciona

| Campo | Valor |
|---|---|
| Sistema | Swag Labs (web) |
| Ambiente | `https://www.saucedemo.com` · Chrome |
| Severidad | Media |
| Prioridad | Media |
| Tipo | Funcional |

**Precondición:** iniciar sesión con `problem_user` / `secret_sauce`.

**Pasos para reproducir**
1. En el catálogo, abrir el selector de orden.
2. Elegir **Name (Z to A)**.

**Resultado esperado:** los productos se muestran ordenados de Z a A.
**Resultado obtenido:** el orden no cambia (sigue de A a Z).

**Impacto:** el usuario no puede ordenar el catálogo.

**Evidencia:** escenario `@bug` en `web-serenity/src/test/resources/features/bugs-conocidos.feature` con capturas en el reporte de Serenity.
