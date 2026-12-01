package co.portfolio.mobile.tasks;

import co.portfolio.mobile.interactions.HideKeyboard;
import co.portfolio.mobile.models.PaymentCard;
import co.portfolio.mobile.models.ShippingAddress;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static co.portfolio.mobile.userinterfaces.CartScreen.PROCEED_TO_CHECKOUT;
import static co.portfolio.mobile.userinterfaces.CheckoutScreens.*;
import static co.portfolio.mobile.userinterfaces.MenuScreen.CART_BUTTON;

/**
 * Pasos del checkout escritos como Tasks "en línea" con Task.where(...):
 * una alternativa más corta a crear una clase por cada tarea.
 */
public class Checkout {

    public static Performable startFromTheCart() {
        return Task.where("{0} abre el carrito y procede al checkout",
                Click.on(CART_BUTTON),
                Click.on(PROCEED_TO_CHECKOUT));
    }

    public static Performable withShippingAddress(ShippingAddress address) {
        return Task.where("{0} ingresa la dirección de envío: " + address,
                Enter.theValue(address.fullName()).into(FULL_NAME),
                Enter.theValue(address.address()).into(ADDRESS),
                Enter.theValue(address.city()).into(CITY),
                Enter.theValue(address.zipCode()).into(ZIP_CODE),
                Enter.theValue(address.country()).into(COUNTRY),
                HideKeyboard.ifVisible(),
                Click.on(TO_PAYMENT));
    }

    public static Performable payingWith(PaymentCard card) {
        return Task.where("{0} paga con " + card,
                Enter.theValue(card.holder()).into(CARD_HOLDER),
                Enter.theValue(card.number()).into(CARD_NUMBER),
                Enter.theValue(card.expiration()).into(EXPIRATION),
                Enter.theValue(card.securityCode()).into(SECURITY_CODE),
                HideKeyboard.ifVisible(),
                Click.on(REVIEW_ORDER));
    }

    public static Performable placingTheOrder() {
        return Task.where("{0} confirma la orden", Click.on(PLACE_ORDER));
    }

    private Checkout() {
    }
}
