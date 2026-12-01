package co.portfolio.mobile.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

import static co.portfolio.mobile.userinterfaces.AppIds.*;

/** Barra superior y menú lateral (menu_header_layout.xml / navigation_layout.xml). */
public class MenuScreen {
    public static final Target MENU_BUTTON = Target.the("botón de menú").located(accessibilityId("View menu"));
    public static final Target LOGIN_OPTION = Target.the("opción Log In del menú").located(text("Log In"));
    public static final Target CART_BUTTON = Target.the("botón del carrito").located(accessibilityId("View cart"));
    public static final Target CART_COUNT = Target.the("contador del carrito").located(id("cartTV"));

    private MenuScreen() {
    }
}
