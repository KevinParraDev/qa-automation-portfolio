# Plan de pruebas

## 1. Objetivo
Verificar la calidad funcional de una "tienda" en sus tres capas (API, app móvil y web) mediante pruebas automatizadas
que se ejecutan en integración continua, y documentar los defectos encontrados.

## 2. Alcance

| Capa | Sistema bajo prueba | Incluido | Fuera de alcance |
|---|---|---|---|
| API | Restful Booker (`https://restful-booker.herokuapp.com`) | Autenticación, CRUD de reservas, filtros, validación de esquemas, errores 403/404 | Rendimiento, seguridad avanzada |
| Móvil | Sauce Labs My Demo App 2.3.0 (Android) | Inicio de sesión, catálogo, detalle, carrito, checkout completo, segundo plano | iOS, biometría, deep links |
| Web | Swag Labs (`https://www.saucedemo.com`) | Inicio de sesión, carrito, checkout, ordenamiento | Compatibilidad multi-navegador, accesibilidad |

## 3. Estrategia

* **Pirámide de pruebas:** la mayor parte de la validación de reglas de negocio se hace por API (rápida y estable);
  la UI (web y móvil) cubre los flujos críticos del usuario.
* **BDD:** los escenarios se escriben en Gherkin en lenguaje de negocio (web y móvil en español, API en inglés/español).
* **Patrón Screenplay** para web y móvil; **Karate** para API.
* **Técnicas de diseño:** partición de equivalencia, valores límite, tablas de decisión y adivinación de errores
  (ver [casos de prueba](casos-de-prueba.md)).
* **Datos de prueba:** cada escenario crea sus propios datos (por API cuando es posible) para que las pruebas sean independientes.

## 4. Tipos de prueba

| Tipo | Cómo se cubre |
|---|---|
| Smoke | Tag `@smoke`, se ejecuta en cada push |
| Regresión | Tag `@regresion`, ejecución completa diaria |
| Negativas | Tag `@negativo` |
| Defectos conocidos | Tag `@bug`, excluido de CI hasta que se corrija el defecto |

## 5. Ambientes y herramientas

| Elemento | Detalle |
|---|---|
| Navegador | Google Chrome (headless en CI) |
| Dispositivo | Emulador Android API 30 (CI) / emulador local |
| CI | GitHub Actions: un workflow por módulo |
| Reportes | Serenity BDD (web/móvil), Karate HTML (API) |
| Gestión de defectos | Markdown en `docs/bugs` (en un proyecto real: Jira) |

## 6. Riesgos

| Riesgo | Mitigación |
|---|---|
| Los sistemas de prueba son públicos y pueden cambiar o estar caídos | Escenario `@smoke` de healthcheck en API; reintentar la ejecución antes de reportar un bug |
| Datos compartidos en Restful Booker (otros usuarios crean y borran reservas) | Cada escenario crea su propia reserva y trabaja solo con su id |
| El emulador en CI es lento | El job móvil se ejecuta bajo demanda y de forma nocturna |

## 7. Criterios de entrada y salida

* **Entrada:** el sistema responde (healthcheck en verde) y el ambiente de CI está disponible.
* **Salida:** el 100% de los escenarios `@smoke` pasan, no hay defectos críticos abiertos sin documentar
  y los reportes están publicados como artefactos.
