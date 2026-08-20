package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.EstaVisible;
import edu.pe.cibertec.ciberbank.tasks.IrAlPerfil;
import edu.pe.cibertec.ciberbank.tasks.VolverAtras;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class PerfilStepDefinitions {

    @Y("abre el perfil")
    public void abre_el_perfil() {
        theActorInTheSpotlight().attemptsTo(
                IrAlPerfil.desdeElMenu()
        );
    }

    @Cuando("cierra sesión desde el perfil")
    public void cierra_sesion_desde_el_perfil() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(PerfilScreen.BOTON_CERRAR_SESION)
        );
    }

    @Entonces("debería ver la pantalla de login")
    public void deberia_ver_la_pantalla_de_login() {
        theActorInTheSpotlight().should(
                seeThat("el campo usuario del login", EstaVisible.el(LoginScreen.CAMPO_USUARIO), is(true))
        );
    }

    @Cuando("presiona el botón atrás del sistema")
    public void presiona_el_boton_atras_del_sistema() {
        theActorInTheSpotlight().attemptsTo(
                VolverAtras.delSistema()
        );
    }

    @Entonces("no debería regresar al dashboard")
    public void no_deberia_regresar_al_dashboard() {
        theActorInTheSpotlight().should(
                seeThat("el menú del dashboard", EstaVisible.el(DashboardScreen.BOTON_MENU), is(false))
        );
    }
}
