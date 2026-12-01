package co.portfolio.web.questions;

import co.portfolio.web.userinterfaces.InventoryPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.ArrayList;
import java.util.List;

public class TheProducts {

    public static Question<List<String>> names() {
        return Question.about("los nombres de los productos").answeredBy(actor ->
                new ArrayList<>(Text.ofEach(InventoryPage.PRODUCT_NAMES).answeredBy(actor)));
    }

    public static Question<List<Double>> prices() {
        return Question.about("los precios de los productos").answeredBy(actor ->
                Text.ofEach(InventoryPage.PRODUCT_PRICES).answeredBy(actor).stream()
                        .map(price -> Double.parseDouble(price.replace("$", "").trim()))
                        .toList());
    }

    private TheProducts() {
    }
}
