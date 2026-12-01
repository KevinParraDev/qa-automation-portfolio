package co.portfolio.mobile.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

import static co.portfolio.mobile.userinterfaces.AppIds.accessibilityId;
import static co.portfolio.mobile.userinterfaces.AppIds.id;

/** Carrito (fragment_cart.xml). */
public class CartScreen {
    public static final Target ITEMS_SUMMARY = Target.the("resumen de productos").located(id("itemsTV"));
    public static final Target PROCEED_TO_CHECKOUT = Target.the("botón proceder al checkout").located(accessibilityId("Confirms products for checkout"));

    private CartScreen() {
    }
}
