package co.portfolio.web.tasks;

import co.portfolio.web.models.Customer;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static co.portfolio.web.userinterfaces.CheckoutPage.*;
import static co.portfolio.web.userinterfaces.InventoryPage.CART_LINK;
import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Va al carrito, inicia el checkout y diligencia los datos de envío. */
public class EnterShippingInformation implements Task {

    private final Customer customer;

    public EnterShippingInformation(Customer customer) {
        this.customer = customer;
    }

    public static EnterShippingInformation of(Customer customer) {
        return instrumented(EnterShippingInformation.class, customer);
    }

    @Override
    @Step("{0} diligencia los datos de envío de #customer")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CART_LINK),
                Click.on(CHECKOUT_BUTTON),
                Enter.theValue(customer.getFirstName()).into(FIRST_NAME),
                Enter.theValue(customer.getLastName()).into(LAST_NAME),
                Enter.theValue(customer.getPostalCode()).into(POSTAL_CODE),
                Click.on(CONTINUE_BUTTON)
        );
    }
}
