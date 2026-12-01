package co.portfolio.mobile.userinterfaces;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

import static co.portfolio.mobile.userinterfaces.AppIds.id;

/** Catálogo (fragment_product_catalog.xml / item_products.xml). */
public class CatalogScreen {
    public static final Target TITLE = Target.the("título del catálogo").located(id("productTV"));

    private CatalogScreen() {
    }

    /** Hace scroll en la lista hasta encontrar el producto por su nombre (UiScrollable). */
    public static Target productNamed(String name) {
        return Target.the("producto " + name).located(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().text(\"" + name + "\"))"));
    }
}
