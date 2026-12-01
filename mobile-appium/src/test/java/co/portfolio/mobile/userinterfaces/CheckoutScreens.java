package co.portfolio.mobile.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

import static co.portfolio.mobile.userinterfaces.AppIds.accessibilityId;
import static co.portfolio.mobile.userinterfaces.AppIds.id;

/** Envío (fragment_checkout_info.xml), pago (fragment_checkout.xml), revisión (fragment_place_order.xml) y confirmación. */
public class CheckoutScreens {
    // Envío
    public static final Target FULL_NAME = Target.the("campo nombre completo").located(id("fullNameET"));
    public static final Target ADDRESS = Target.the("campo dirección").located(id("address1ET"));
    public static final Target CITY = Target.the("campo ciudad").located(id("cityET"));
    public static final Target ZIP_CODE = Target.the("campo código postal").located(id("zipET"));
    public static final Target COUNTRY = Target.the("campo país").located(id("countryET"));
    public static final Target TO_PAYMENT = Target.the("botón ir al pago").located(accessibilityId("Saves user info for checkout"));

    // Pago
    public static final Target CARD_HOLDER = Target.the("campo titular").located(id("nameET"));
    public static final Target CARD_NUMBER = Target.the("campo número de tarjeta").located(id("cardNumberET"));
    public static final Target EXPIRATION = Target.the("campo vencimiento").located(id("expirationDateET"));
    public static final Target SECURITY_CODE = Target.the("campo CVV").located(id("securityCodeET"));
    public static final Target REVIEW_ORDER = Target.the("botón revisar orden").located(accessibilityId("Saves payment info and launches screen to review checkout data"));

    // Revisión y confirmación
    public static final Target PLACE_ORDER = Target.the("botón confirmar orden").located(accessibilityId("Completes the process of checkout"));
    public static final Target COMPLETE_TITLE = Target.the("título de compra completa").located(id("completeTV"));

    private CheckoutScreens() {
    }
}
