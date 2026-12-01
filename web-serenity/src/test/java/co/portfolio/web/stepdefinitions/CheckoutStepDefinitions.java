package co.portfolio.web.stepdefinitions;

import co.portfolio.web.models.Customer;
import co.portfolio.web.questions.ThePage;
import co.portfolio.web.tasks.CompletePurchase;
import co.portfolio.web.tasks.EnterShippingInformation;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class CheckoutStepDefinitions {

    @Cuando("{actor} finaliza la compra con los datos de envío:")
    public void completesPurchase(Actor actor, DataTable data) {
        Customer customer = Customer.fromRow(data.asMaps().get(0));
        actor.attemptsTo(CompletePurchase.forCustomer(customer));
    }

    @Cuando("{actor} intenta continuar la compra con los datos de envío:")
    public void triesToContinue(Actor actor, DataTable data) {
        Customer customer = Customer.fromRow(data.asMaps().get(0));
        actor.attemptsTo(EnterShippingInformation.of(customer));
    }

    @Entonces("{actor} debería ver la confirmación {string}")
    public void shouldSeeConfirmation(Actor actor, String message) {
        actor.should(seeThat(ThePage.orderConfirmation(), equalTo(message)));
    }

    @Entonces("{actor} debería ver en el checkout el error {string}")
    public void shouldSeeCheckoutError(Actor actor, String message) {
        actor.should(seeThat(ThePage.checkoutError(), containsString(message)));
    }
}
