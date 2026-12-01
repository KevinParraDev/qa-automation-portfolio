package co.portfolio.mobile.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

import static co.portfolio.mobile.userinterfaces.AppIds.accessibilityId;
import static co.portfolio.mobile.userinterfaces.AppIds.id;

/** Pantalla de login (fragment_login.xml). */
public class LoginScreen {
    public static final Target USERNAME = Target.the("campo usuario").located(id("nameET"));
    public static final Target PASSWORD = Target.the("campo clave").located(id("passwordET"));
    public static final Target LOGIN_BUTTON = Target.the("botón login").located(accessibilityId("Tap to login with given credentials"));
    public static final Target USERNAME_ERROR = Target.the("error del usuario").located(id("nameErrorTV"));
    public static final Target PASSWORD_ERROR = Target.the("error de la clave").located(id("passwordErrorTV"));

    private LoginScreen() {
    }
}
