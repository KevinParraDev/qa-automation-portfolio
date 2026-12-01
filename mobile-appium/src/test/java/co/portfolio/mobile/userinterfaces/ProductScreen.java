package co.portfolio.mobile.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

import static co.portfolio.mobile.userinterfaces.AppIds.accessibilityId;
import static co.portfolio.mobile.userinterfaces.AppIds.id;

/** Detalle de producto (fragment_product_detail.xml). */
public class ProductScreen {
    public static final Target INCREASE_QUANTITY = Target.the("botón aumentar cantidad").located(accessibilityId("Increase item quantity"));
    public static final Target QUANTITY = Target.the("cantidad").located(id("noTV"));
    public static final Target ADD_TO_CART = Target.the("botón agregar al carrito").located(accessibilityId("Tap to add product to cart"));

    private ProductScreen() {
    }
}
