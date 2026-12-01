package co.portfolio.web.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.annotations.Step;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenTheStore implements Task {

    public static OpenTheStore homePage() {
        return instrumented(OpenTheStore.class);
    }

    @Override
    @Step("{0} abre la tienda Swag Labs")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url("https://www.saucedemo.com"));
    }
}
