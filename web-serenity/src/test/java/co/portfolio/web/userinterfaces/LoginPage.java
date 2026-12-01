package co.portfolio.web.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {
    public static final Target USERNAME = Target.the("campo usuario").locatedBy("#user-name");
    public static final Target PASSWORD = Target.the("campo clave").locatedBy("#password");
    public static final Target LOGIN_BUTTON = Target.the("botón login").locatedBy("#login-button");
    public static final Target ERROR_MESSAGE = Target.the("mensaje de error").locatedBy("[data-test='error']");

    private LoginPage() {
    }
}
