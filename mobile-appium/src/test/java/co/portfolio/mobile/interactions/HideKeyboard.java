package co.portfolio.mobile.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriverException;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Oculta el teclado si está abierto (evita que tape los botones del formulario). */
public class HideKeyboard implements Interaction {

    public static HideKeyboard ifVisible() {
        return instrumented(HideKeyboard.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            ((JavascriptExecutor) BrowseTheWeb.as(actor).getDriver()).executeScript("mobile: hideKeyboard");
        } catch (WebDriverException keyboardNotShown) {
            // El teclado no estaba visible: no hay nada que ocultar
        }
    }
}
