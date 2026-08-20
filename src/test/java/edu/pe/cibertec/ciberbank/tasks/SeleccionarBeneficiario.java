package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionarBeneficiario implements Task {

    private final String nombre;

    public SeleccionarBeneficiario(String nombre) {
        this.nombre = nombre;
    }

    public static SeleccionarBeneficiario llamado(String nombre) {
        return new SeleccionarBeneficiario(nombre);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TransferenciaScreen.SPINNER_BENEFICIARIO),
                WaitUntil.the(TransferenciaScreen.opcionBeneficiario(nombre), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(TransferenciaScreen.opcionBeneficiario(nombre))
        );
    }
}
