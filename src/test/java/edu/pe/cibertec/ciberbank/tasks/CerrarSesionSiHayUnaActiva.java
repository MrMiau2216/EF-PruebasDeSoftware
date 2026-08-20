package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.questions.EstaVisible;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

/**
 * Cierra la sesión activa de jaime que dejó el Antecedentes, para poder ingresar con otro
 * usuario dentro del mismo escenario (la app no vuelve a mostrar el login por si sola). Solo la
 * usa el paso "inició sesión con el usuario", que siempre se ejecuta con el dashboard visible.
 */
public class CerrarSesionSiHayUnaActiva implements Task {

    public static CerrarSesionSiHayUnaActiva laHay() {
        return new CerrarSesionSiHayUnaActiva();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        boolean haySesionActiva = actor.asksFor(EstaVisible.el(DashboardScreen.SALDO_PRINCIPAL))
                && !actor.asksFor(EstaVisible.el(LoginScreen.CAMPO_USUARIO));
        if (haySesionActiva) {
            actor.attemptsTo(CerrarSesion.desdeElMenu());
        }
    }
}
