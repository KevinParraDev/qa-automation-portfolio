package co.portfolio.web.questions;

import co.portfolio.web.userinterfaces.CheckoutPage;
import co.portfolio.web.userinterfaces.InventoryPage;
import co.portfolio.web.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ThePage {

    public static Question<String> title() {
        return Text.of(InventoryPage.TITLE).describedAs("el título de la página");
    }

    public static Question<String> loginError() {
        return Text.of(LoginPage.ERROR_MESSAGE).describedAs("el mensaje de error del login");
    }

    public static Question<String> checkoutError() {
        return Text.of(CheckoutPage.ERROR_MESSAGE).describedAs("el mensaje de error del checkout");
    }

    public static Question<String> orderConfirmation() {
        return Text.of(CheckoutPage.COMPLETE_HEADER).describedAs("la confirmación de la orden");
    }

    private ThePage() {
    }
}
