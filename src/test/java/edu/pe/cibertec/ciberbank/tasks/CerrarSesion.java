package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class CerrarSesion implements Task {

    public static CerrarSesion desdeElMenu() {
        return new CerrarSesion();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                IrAlPerfil.desdeElMenu(),
                Click.on(PerfilScreen.BOTON_CERRAR_SESION)
        );
    }
}
