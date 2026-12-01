package co.portfolio.mobile.tasks;

import co.portfolio.mobile.interactions.HideKeyboard;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static co.portfolio.mobile.userinterfaces.LoginScreen.*;
import static co.portfolio.mobile.userinterfaces.MenuScreen.LOGIN_OPTION;
import static co.portfolio.mobile.userinterfaces.MenuScreen.MENU_BUTTON;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class LogIn implements Task {

    private final String username;
    private final String password;

    public LogIn(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static LogIn withCredentials(String username, String password) {
        return instrumented(LogIn.class, username, password);
    }

    @Override
    @Step("{0} inicia sesión en la app con '#username'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(MENU_BUTTON),
                Click.on(LOGIN_OPTION),
                Enter.theValue(username).into(USERNAME),
                Enter.theValue(password).into(PASSWORD),
                HideKeyboard.ifVisible(),
                Click.on(LOGIN_BUTTON)
        );
    }
}
