package co.portfolio.web.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static co.portfolio.web.userinterfaces.InventoryPage.ADD_TO_CART;
import static co.portfolio.web.userinterfaces.InventoryPage.slugOf;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AddToCart implements Task {

    private final String product;

    public AddToCart(String product) {
        this.product = product;
    }

    public static AddToCart theProduct(String product) {
        return instrumented(AddToCart.class, product);
    }

    @Override
    @Step("{0} agrega '#product' al carrito")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(ADD_TO_CART.of(slugOf(product))));
    }
}
