package co.portfolio.web.stepdefinitions;

import co.portfolio.web.questions.TheCart;
import co.portfolio.web.tasks.AddToCart;
import co.portfolio.web.tasks.RemoveFromCart;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CartStepDefinitions {

    @Dado("que {actor} agregó al carrito el producto {string}")
    public void hasAddedProduct(Actor actor, String product) {
        actor.wasAbleTo(AddToCart.theProduct(product));
    }

    @Cuando("{actor} agrega al carrito los productos:")
    public void addsProducts(Actor actor, List<String> products) {
        products.forEach(product -> actor.attemptsTo(AddToCart.theProduct(product)));
    }

    @Cuando("{actor} quita del carrito el producto {string}")
    public void removesProduct(Actor actor, String product) {
        actor.attemptsTo(RemoveFromCart.theProduct(product));
    }

    @Entonces("el carrito de {actor} debería mostrar {int} productos")
    public void cartShouldShow(Actor actor, int count) {
        actor.should(seeThat(TheCart.itemCount(), equalTo(count)));
    }

    @Entonces("el carrito de {actor} debería estar vacío")
    public void cartShouldBeEmpty(Actor actor) {
        actor.should(seeThat(TheCart.itemCount(), equalTo(0)));
    }
}
