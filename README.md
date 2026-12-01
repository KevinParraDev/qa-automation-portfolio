# QA Automation Portfolio

[![API tests](../../actions/workflows/api-tests.yml/badge.svg)](../../actions/workflows/api-tests.yml)
[![Web tests](../../actions/workflows/web-tests.yml/badge.svg)](../../actions/workflows/web-tests.yml)
[![Mobile tests](../../actions/workflows/mobile-tests.yml/badge.svg)](../../actions/workflows/mobile-tests.yml)

End-to-end test automation portfolio covering the three layers of a product: **REST API**, **mobile app** and **web app**.
Every module follows industry practices used in QA teams: BDD with Gherkin, the **Screenplay pattern**, data-driven tests,
negative testing, schema validation, CI pipelines and living documentation (Serenity / Karate reports).

> 🇪🇸 **Resumen en español:** portafolio de automatización de pruebas con **Karate** (API), **Appium + Serenity Screenplay** (móvil)
> y **Serenity Screenplay + Cucumber** (web). Incluye plan de pruebas, casos de prueba y reportes de bugs en [`docs/`](docs/).

| Module | System under test | Stack | What it shows |
|---|---|---|---|
| [`api-karate`](api-karate) | [Restful Booker API](https://restful-booker.herokuapp.com/apidoc/index.html) | Karate 1.5 · Maven · JUnit 5 | Auth token reuse (`callonce`), full CRUD, JSON schema validation, data-driven tests from JSON, negative tests, parallel execution, environments |
| [`mobile-appium`](mobile-appium) | [Sauce Labs My Demo App (Android)](https://github.com/saucelabs/my-demo-app-android) | Appium 2 · UiAutomator2 · Serenity BDD 4 · Screenplay · Cucumber · Gradle | Native app automation, accessibility-id / resource-id locators, scrolling, background/foreground, full checkout flow |
| [`web-serenity`](web-serenity) | [Swag Labs (saucedemo.com)](https://www.saucedemo.com) | Serenity BDD 4 · Screenplay · Cucumber (Gherkin in Spanish) · Selenium 4 · Gradle | Screenplay tasks/questions, Scenario Outlines, cart & checkout flows, sorting validation |

## Architecture

```
qa-automation-portfolio/
├── api-karate/        → Karate (Maven)            REST API tests
├── mobile-appium/     → Appium + Serenity (Gradle) Android native app tests
├── web-serenity/      → Serenity + Selenium (Gradle) Web UI tests
├── docs/              → Test plan, test cases, bug reports
└── .github/workflows/ → CI pipelines (one per module)
```

The mobile and web modules share **the same Screenplay design**: actors with abilities perform *Tasks* made of *Interactions*
and verify the system through *Questions*. Only the *Targets* (locators) and the driver configuration change between web and mobile.

## Requirements

| Tool | Version | Needed for |
|---|---|---|
| JDK | 17 | all modules |
| Maven | 3.9+ (or the included `mvnw`) | `api-karate` |
| Gradle | included wrapper (`gradlew`) | `web-serenity`, `mobile-appium` |
| Google Chrome | latest | `web-serenity` |
| Node.js 20+, Appium 2, UiAutomator2 driver, Android SDK + emulator | — | `mobile-appium` |

## How to run

```bash
# API (Karate)
cd api-karate && ./mvnw test                          # all except @bug
./mvnw test -Dkarate.options="--tags @smoke"          # only smoke

# Web (Serenity Screenplay)
cd web-serenity && ./gradlew clean test -Dheadless.mode=true
./gradlew clean test -Dcucumber.filter.tags="@smoke"

# Mobile (Appium) – see mobile-appium/README.md for the full setup
cd mobile-appium && ./scripts/download-app.sh
appium &                                              # Appium server on :4723
./gradlew clean test
```

Reports:

* Karate → `api-karate/target/karate-reports/karate-summary.html`
* Serenity (web / mobile) → `<module>/target/site/serenity/index.html`

## Tags

| Tag | Meaning |
|---|---|
| `@smoke` | Critical path, runs on every push |
| `@regresion` | Full regression suite |
| `@negativo` | Negative / error-handling scenarios |
| `@e2e` | Complete business flow |
| `@bug` | Scenario that documents a **known defect**. It asserts the *expected* behaviour, so it fails until the bug is fixed. Excluded from CI by default (see [`docs/bugs`](docs/bugs)). |

## Documentation

* [Test plan](docs/plan-de-pruebas.md)
* [Test cases](docs/casos-de-prueba.md)
* [Bug reports](docs/bugs)

## Design decisions

* **Screenplay over Page Objects** for UI tests: small single-responsibility classes, reusable between web and mobile, readable business-level steps.
* **Karate for APIs**: no step definitions needed, built-in JSON matching and schema markers, parallel runner and HTML reports out of the box.
* **Known bugs are tests, not comments**: `@bug` scenarios keep defects visible and turn green automatically when they are fixed.
* **Mobile CI runs on demand** (`workflow_dispatch` + nightly) because Android emulators on hosted runners are slow; API and web run on every push.
