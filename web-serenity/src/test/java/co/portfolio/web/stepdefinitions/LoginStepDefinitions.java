package co.portfolio.web.stepdefinitions;

import co.portfolio.web.questions.ThePage;
import co.portfolio.web.tasks.Login;
import co.portfolio.web.tasks.OpenTheStore;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class LoginStepDefinitions {

    private static final String DEFAULT_PASSWORD = "secret_sauce";

    @Dado("que {actor} abre la tienda")
    public void openStore(Actor actor) {
        actor.wasAbleTo(OpenTheStore.homePage());
    }

    @Dado("que {actor} inició sesión como {string}")
    public void loggedInAs(Actor actor, String username) {
        actor.wasAbleTo(
                OpenTheStore.homePage(),
                Login.withCredentials(username, DEFAULT_PASSWORD)
        );
    }

    @Cuando("{actor} inicia sesión con usuario {string} y clave {string}")
    public void logIn(Actor actor, String username, String password) {
        actor.attemptsTo(Login.withCredentials(username, password));
    }

    @Entonces("{actor} debería ver el catálogo con el título {string}")
    public void shouldSeeCatalog(Actor actor, String title) {
        actor.should(seeThat(ThePage.title(), equalTo(title)));
    }

    @Entonces("{actor} debería ver un mensaje de error que contiene {string}")
    public void shouldSeeLoginError(Actor actor, String message) {
        actor.should(seeThat(ThePage.loginError(), containsString(message)));
    }
}
