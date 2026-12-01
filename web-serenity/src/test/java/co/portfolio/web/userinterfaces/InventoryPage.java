package co.portfolio.web.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class InventoryPage {
    public static final Target TITLE = Target.the("título de la página").locatedBy("[data-test='title']");
    public static final Target SORT_SELECT = Target.the("selector de orden").locatedBy("[data-test='product-sort-container']");
    public static final Target PRODUCT_NAMES = Target.the("nombres de los productos").locatedBy("[data-test='inventory-item-name']");
    public static final Target PRODUCT_PRICES = Target.the("precios de los productos").locatedBy("[data-test='inventory-item-price']");
    public static final Target ADD_TO_CART = Target.the("botón agregar {0}").locatedBy("[data-test='add-to-cart-{0}']");
    public static final Target REMOVE_FROM_CART = Target.the("botón quitar {0}").locatedBy("[data-test='remove-{0}']");
    public static final Target CART_BADGE = Target.the("contador del carrito").locatedBy("[data-test='shopping-cart-badge']");
    public static final Target CART_LINK = Target.the("ícono del carrito").locatedBy("[data-test='shopping-cart-link']");

    private InventoryPage() {
    }

    /** "Sauce Labs Backpack" -> "sauce-labs-backpack", el formato de los data-test de Swag Labs. */
    public static String slugOf(String productName) {
        return productName.trim().toLowerCase().replace(' ', '-');
    }
}
