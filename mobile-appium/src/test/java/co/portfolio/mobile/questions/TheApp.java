package co.portfolio.mobile.questions;

import co.portfolio.mobile.userinterfaces.CatalogScreen;
import co.portfolio.mobile.userinterfaces.CheckoutScreens;
import co.portfolio.mobile.userinterfaces.LoginScreen;
import co.portfolio.mobile.userinterfaces.MenuScreen;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TheApp {

    public static Question<String> catalogTitle() {
        return Text.of(CatalogScreen.TITLE).describedAs("el título del catálogo");
    }

    public static Question<String> usernameError() {
        return Text.of(LoginScreen.USERNAME_ERROR).describedAs("el error del campo usuario");
    }

    public static Question<String> passwordError() {
        return Text.of(LoginScreen.PASSWORD_ERROR).describedAs("el error del campo clave");
    }

    public static Question<Integer> cartCount() {
        return Question.about("la cantidad del carrito").answeredBy(actor ->
                Integer.parseInt(Text.of(MenuScreen.CART_COUNT).answeredBy(actor).trim()));
    }

    public static Question<String> checkoutCompleteTitle() {
        return Text.of(CheckoutScreens.COMPLETE_TITLE).describedAs("el título de la compra completa");
    }

    private TheApp() {
    }
}
