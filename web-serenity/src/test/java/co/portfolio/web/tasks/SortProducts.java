package co.portfolio.web.tasks;

import co.portfolio.web.userinterfaces.InventoryPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SortProducts implements Task {

    private final String criteria;

    public SortProducts(String criteria) {
        this.criteria = criteria;
    }

    /** @param criteria texto visible de la opción, por ejemplo "Price (low to high)" */
    public static SortProducts by(String criteria) {
        return instrumented(SortProducts.class, criteria);
    }

    @Override
    @Step("{0} ordena los productos por '#criteria'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(SelectFromOptions.byVisibleText(criteria).from(InventoryPage.SORT_SELECT));
    }
}
