package co.portfolio.mobile.stepdefinitions;

import co.portfolio.mobile.interactions.SendAppToBackground;
import co.portfolio.mobile.models.PaymentCard;
import co.portfolio.mobile.models.ShippingAddress;
import co.portfolio.mobile.questions.TheApp;
import co.portfolio.mobile.tasks.AddProductToCart;
import co.portfolio.mobile.tasks.Checkout;
import co.portfolio.mobile.tasks.LogIn;
import co.portfolio.mobile.tasks.OpenTheApp;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class MobileStepDefinitions {

    private static final String VALID_USER = "bod@example.com";
    private static final String VALID_PASSWORD = "10203040";

    // ---------- Sesión ----------

    @Dado("que {actor} abre la app")
    public void opensTheApp(Actor actor) {
        actor.wasAbleTo(OpenTheApp.onTheCatalog());
    }

    @Dado("que {actor} inició sesión en la app")
    public void hasLoggedIn(Actor actor) {
        actor.wasAbleTo(
                OpenTheApp.onTheCatalog(),
                LogIn.withCredentials(VALID_USER, VALID_PASSWORD));
    }

    @Cuando("{actor} inicia sesión con usuario {string} y clave {string}")
    public void logsIn(Actor actor, String username, String password) {
        actor.attemptsTo(LogIn.withCredentials(username, password));
    }

    @Entonces("{actor} debería ver el catálogo {string}")
    public void shouldSeeCatalog(Actor actor, String title) {
        actor.should(seeThat(TheApp.catalogTitle(), equalTo(title)));
    }

    @Entonces("{actor} debería ver el error de usuario {string}")
    public void shouldSeeUsernameError(Actor actor, String message) {
        actor.should(seeThat(TheApp.usernameError(), equalTo(message)));
    }

    @Entonces("{actor} debería ver el error de clave {string}")
    public void shouldSeePasswordError(Actor actor, String message) {
        actor.should(seeThat(TheApp.passwordError(), equalTo(message)));
    }

    // ---------- Carrito ----------

    @Cuando("{actor} agrega {int} unidad(es) del producto {string} al carrito")
    public void addsProduct(Actor actor, Integer quantity, String product) {
        actor.attemptsTo(AddProductToCart.named(product, quantity));
    }

    @Cuando("{actor} envía la app a segundo plano por {int} segundos")
    public void sendsToBackground(Actor actor, Integer seconds) {
        actor.attemptsTo(SendAppToBackground.forSeconds(seconds));
    }

    @Entonces("el carrito de {actor} debería mostrar {int} producto(s)")
    public void cartShouldShow(Actor actor, Integer count) {
        actor.should(seeThat(TheApp.cartCount(), equalTo(count)));
    }

    // ---------- Checkout ----------

    @Cuando("{actor} va al checkout desde el carrito")
    public void goesToCheckout(Actor actor) {
        actor.attemptsTo(Checkout.startFromTheCart());
    }

    @Y("{actor} ingresa la dirección de envío:")
    public void entersShippingAddress(Actor actor, DataTable data) {
        actor.attemptsTo(Checkout.withShippingAddress(ShippingAddress.fromRow(data.asMaps().get(0))));
    }

    @Y("{actor} paga con la tarjeta:")
    public void paysWith(Actor actor, DataTable data) {
        actor.attemptsTo(Checkout.payingWith(PaymentCard.fromRow(data.asMaps().get(0))));
    }

    @Y("{actor} confirma la orden")
    public void placesTheOrder(Actor actor) {
        actor.attemptsTo(Checkout.placingTheOrder());
    }

    @Entonces("{actor} debería ver la pantalla {string}")
    public void shouldSeeCheckoutComplete(Actor actor, String title) {
        actor.should(seeThat(TheApp.checkoutCompleteTitle(), equalTo(title)));
    }
}
