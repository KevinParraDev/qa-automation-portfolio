package co.portfolio.mobile.userinterfaces;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/** Utilidades para construir locators de la app (los resource-id llevan el paquete como prefijo). */
final class AppIds {

    static final String PACKAGE = "com.saucelabs.mydemoapp.android";

    static By id(String resourceId) {
        return AppiumBy.id(PACKAGE + ":id/" + resourceId);
    }

    static By accessibilityId(String contentDescription) {
        return AppiumBy.accessibilityId(contentDescription);
    }

    static By text(String text) {
        return AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")");
    }

    private AppIds() {
    }
}
