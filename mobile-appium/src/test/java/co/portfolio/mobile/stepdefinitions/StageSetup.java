package co.portfolio.mobile.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class StageSetup {

    @Before
    public void setTheStage() {
        // OnlineCast le da a cada actor la habilidad de usar su propia sesión de Appium
        OnStage.setTheStage(new OnlineCast());
    }

    /** Convierte "Ana" (o cualquier nombre con mayúscula inicial) en un actor de Screenplay. */
    @ParameterType("[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+")
    public Actor actor(String name) {
        return OnStage.theActorCalled(name);
    }
}
