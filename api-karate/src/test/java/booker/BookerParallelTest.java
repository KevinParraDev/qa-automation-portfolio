package booker;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Ejecuta todos los .feature de "booker" en paralelo y hace fallar el build si algún escenario falla.
 * Por defecto excluye @ignore (features reutilizables) y @bug (defectos conocidos).
 * Se puede cambiar el filtro con: mvn test -Dkarate.options="--tags @smoke"
 */
class BookerParallelTest {

    @Test
    void runAllFeatures() {
        Results results = Runner.path("classpath:booker")
                .tags("~@ignore", "~@bug")
                .outputCucumberJson(true)
                .parallel(4);
        assertEquals(0, results.getFailCount(), results.getErrorMessages());
    }
}
