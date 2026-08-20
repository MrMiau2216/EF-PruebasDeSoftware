package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Interactive;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

/**
 * Appium 2 eliminó las TouchAction de Appium 1: el swipe se hace con acciones W3C
 * (PointerInput + Sequence). Se hacen swipes repetidos y se detiene apenas cambia el
 * contador, porque un scrollToEnd cargaría las 32 filas de una vez y el escenario
 * espera pasar de "15 de 32" a exactamente "30 de 32".
 */
public class DesplazarLista implements Task {

    private static final int INTENTOS_MAXIMOS = 10;

    public static DesplazarLista hastaQueElContadorCambie() {
        return new DesplazarLista();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String contadorInicial = actor.asksFor(TextoDe.el(MovimientosScreen.TOTAL_MOVIMIENTOS));
        for (int intento = 0; intento < INTENTOS_MAXIMOS; intento++) {
            swipeHaciaArriba(actor);
            String contadorActual = actor.asksFor(TextoDe.el(MovimientosScreen.TOTAL_MOVIMIENTOS));
            if (!contadorActual.equals(contadorInicial)) {
                return;
            }
        }
    }

    private <T extends Actor> void swipeHaciaArriba(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        if (driver instanceof WebDriverFacade) {
            driver = ((WebDriverFacade) driver).getProxiedDriver();
        }

        Rectangle limites = MovimientosScreen.LISTA_MOVIMIENTOS.resolveFor(actor).getRect();
        int centroX = limites.getX() + limites.getWidth() / 2;
        Point inicio = new Point(centroX, limites.getY() + (int) (limites.getHeight() * 0.8));
        Point fin = new Point(centroX, limites.getY() + (int) (limites.getHeight() * 0.2));

        PointerInput dedo = new PointerInput(PointerInput.Kind.TOUCH, "dedo");
        Sequence swipe = new Sequence(dedo, 0);
        swipe.addAction(dedo.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), inicio.x, inicio.y));
        swipe.addAction(dedo.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(dedo.createPointerMove(Duration.ofMillis(400), PointerInput.Origin.viewport(), fin.x, fin.y));
        swipe.addAction(dedo.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((Interactive) driver).perform(Collections.singletonList(swipe));
    }
}
