package co.portfolio.web.stepdefinitions;

import co.portfolio.web.questions.TheProducts;
import co.portfolio.web.tasks.SortProducts;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class SortingStepDefinitions {

    @Cuando("{actor} ordena los productos por {string}")
    public void sortsProducts(Actor actor, String criteria) {
        actor.attemptsTo(SortProducts.by(criteria));
    }

    @Entonces("{actor} debería ver los productos ordenados por {string}")
    public void shouldSeeSortedProducts(Actor actor, String order) {
        switch (order) {
            case "nombre ascendente" -> shouldSeeNames(actor, Comparator.naturalOrder());
            case "nombre descendente" -> shouldSeeNames(actor, Comparator.reverseOrder());
            case "precio ascendente" -> shouldSeePrices(actor, Comparator.naturalOrder());
            case "precio descendente" -> shouldSeePrices(actor, Comparator.reverseOrder());
            default -> throw new IllegalArgumentException("Orden no soportado: " + order);
        }
    }

    private void shouldSeeNames(Actor actor, Comparator<String> comparator) {
        List<String> expected = new ArrayList<>(actor.asksFor(TheProducts.names()));
        expected.sort(comparator);
        actor.should(seeThat(TheProducts.names(), equalTo(expected)));
    }

    private void shouldSeePrices(Actor actor, Comparator<Double> comparator) {
        List<Double> expected = new ArrayList<>(actor.asksFor(TheProducts.prices()));
        expected.sort(comparator);
        actor.should(seeThat(TheProducts.prices(), equalTo(expected)));
    }
}
