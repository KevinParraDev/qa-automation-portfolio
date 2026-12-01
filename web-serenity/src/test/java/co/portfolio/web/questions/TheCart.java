package co.portfolio.web.questions;

import co.portfolio.web.userinterfaces.InventoryPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.questions.Text;

public class TheCart {

    /** Número que muestra el ícono del carrito (0 si no hay contador visible). */
    public static Question<Integer> itemCount() {
        return Question.about("la cantidad de productos en el carrito").answeredBy(actor -> {
            boolean visible = Visibility.of(InventoryPage.CART_BADGE).answeredBy(actor);
            return visible ? Integer.parseInt(Text.of(InventoryPage.CART_BADGE).answeredBy(actor).trim()) : 0;
        });
    }

    private TheCart() {
    }
}
