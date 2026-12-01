package co.portfolio.mobile.tasks;

import co.portfolio.mobile.userinterfaces.CatalogScreen;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OpenTheApp implements Task {

    public static OpenTheApp onTheCatalog() {
        return instrumented(OpenTheApp.class);
    }

    @Override
    @Step("{0} abre la app y espera el catálogo")
    public <T extends Actor> void performAs(T actor) {
        // La primera interacción inicia la sesión de Appium; la pantalla de bienvenida tarda unos segundos
        actor.attemptsTo(WaitUntil.the(CatalogScreen.TITLE, isVisible()).forNoMoreThan(30).seconds());
    }
}
