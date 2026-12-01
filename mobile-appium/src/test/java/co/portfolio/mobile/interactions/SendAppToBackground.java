package co.portfolio.mobile.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Simula que el usuario sale de la app (botón Home) y vuelve después de unos segundos. */
public class SendAppToBackground implements Interaction {

    private final Integer seconds;

    public SendAppToBackground(Integer seconds) {
        this.seconds = seconds;
    }

    public static SendAppToBackground forSeconds(Integer seconds) {
        return instrumented(SendAppToBackground.class, seconds);
    }

    @Override
    @Step("{0} envía la app a segundo plano por #seconds segundos")
    public <T extends Actor> void performAs(T actor) {
        JavascriptExecutor driver = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
        driver.executeScript("mobile: backgroundApp", Map.of("seconds", seconds));
    }
}
