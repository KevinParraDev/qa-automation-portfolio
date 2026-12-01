package co.portfolio.mobile.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static co.portfolio.mobile.userinterfaces.CatalogScreen.productNamed;
import static co.portfolio.mobile.userinterfaces.ProductScreen.ADD_TO_CART;
import static co.portfolio.mobile.userinterfaces.ProductScreen.INCREASE_QUANTITY;
import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Busca el producto con scroll, ajusta la cantidad en el detalle y lo agrega al carrito. */
public class AddProductToCart implements Task {

    private final String product;
    private final Integer quantity;

    public AddProductToCart(String product, Integer quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public static AddProductToCart named(String product, Integer quantity) {
        return instrumented(AddProductToCart.class, product, quantity);
    }

    @Override
    @Step("{0} agrega #quantity unidad(es) de '#product' al carrito")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(productNamed(product)));
        for (int i = 1; i < quantity; i++) {
            actor.attemptsTo(Click.on(INCREASE_QUANTITY));
        }
        actor.attemptsTo(Click.on(ADD_TO_CART));
    }
}
