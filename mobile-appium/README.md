# mobile-appium · Sauce Labs My Demo App (Android)

Pruebas de una app **nativa Android** con **Appium 2 + UiAutomator2**, escritas con **Serenity BDD + Screenplay + Cucumber**.
Las Tasks y Questions siguen el mismo diseño que el módulo web: solo cambian los *Targets* y el driver.

## Preparar el entorno (una sola vez)

1. **JDK 17**, **Node.js 20+** y **Android Studio**.
2. En Android Studio → *Device Manager*: crea un emulador (por ejemplo Pixel 6, API 30–34) y arráncalo.
3. Variables de entorno:
   ```bash
   export ANDROID_HOME="$HOME/Library/Android/sdk"        # macOS
   export PATH="$ANDROID_HOME/platform-tools:$PATH"
   adb devices                                             # debe mostrar emulator-5554  device
   ```
4. Appium y el driver:
   ```bash
   npm install -g appium
   appium driver install uiautomator2
   appium driver doctor uiautomator2                       # revisa que no falte nada
   ```
5. Descarga la app (APK oficial de los releases de Sauce Labs):
   ```bash
   ./scripts/download-app.sh
   ```

## Ejecutar

```bash
appium                                   # en otra terminal, puerto 4723
./gradlew clean test                     # todos los escenarios (excepto @bug)
./gradlew clean test -Dcucumber.filter.tags="@smoke"
./gradlew clean test -Dappium.deviceName=emulator-5556   # otro dispositivo
```

Reporte: `target/site/serenity/index.html` (con captura de pantalla en cada paso).

## Locators

Los locators salen del código fuente de la app ([layouts en GitHub](https://github.com/saucelabs/my-demo-app-android/tree/main/app/src/main/res/layout)).
Están centralizados en `userinterfaces/` y siguen este orden de preferencia:

1. **accessibilityId** (`content-desc`), por ejemplo `"Tap to login with given credentials"`.
2. **resource-id**, por ejemplo `com.saucelabs.mydemoapp.android:id/nameET`.
3. **UiAutomator**, para texto y scroll: `new UiScrollable(...).scrollIntoView(...)`.

Si una versión nueva de la app cambia algún elemento, ábrela en **Appium Inspector** y actualiza solo la clase de `userinterfaces/` correspondiente.
