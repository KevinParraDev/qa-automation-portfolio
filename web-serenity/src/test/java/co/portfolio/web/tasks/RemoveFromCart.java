package co.portfolio.web.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static co.portfolio.web.userinterfaces.InventoryPage.REMOVE_FROM_CART;
import static co.portfolio.web.userinterfaces.InventoryPage.slugOf;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RemoveFromCart implements Task {

    private final String product;

    public RemoveFromCart(String product) {
        this.product = product;
    }

    public static RemoveFromCart theProduct(String product) {
        return instrumented(RemoveFromCart.class, product);
    }

    @Override
    @Step("{0} quita '#product' del carrito")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(REMOVE_FROM_CART.of(slugOf(product))));
    }
}
