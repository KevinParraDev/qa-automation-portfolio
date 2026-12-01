package co.portfolio.web.tasks;

import co.portfolio.web.models.Customer;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static co.portfolio.web.userinterfaces.CheckoutPage.FINISH_BUTTON;
import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Tarea de negocio compuesta por otra tarea + una interacción. */
public class CompletePurchase implements Task {

    private final Customer customer;

    public CompletePurchase(Customer customer) {
        this.customer = customer;
    }

    public static CompletePurchase forCustomer(Customer customer) {
        return instrumented(CompletePurchase.class, customer);
    }

    @Override
    @Step("{0} finaliza la compra para #customer")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                EnterShippingInformation.of(customer),
                Click.on(FINISH_BUTTON)
        );
    }
}
