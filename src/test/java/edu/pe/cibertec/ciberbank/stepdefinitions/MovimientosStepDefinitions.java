package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.AbrirMovimientos;
import edu.pe.cibertec.ciberbank.tasks.DesplazarLista;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class MovimientosStepDefinitions {

    @Y("abre la pantalla de movimientos")
    public void abre_la_pantalla_de_movimientos() {
        theActorInTheSpotlight().attemptsTo(
                AbrirMovimientos.desdeElDashboard()
        );
    }

    @Entonces("debería ver el contador {string}")
    public void deberia_ver_el_contador(String contador) {
        theActorInTheSpotlight().should(
                seeThat("el contador de movimientos", TextoDe.el(MovimientosScreen.TOTAL_MOVIMIENTOS), is(contador))
        );
    }

    @Cuando("desplaza la lista de movimientos")
    public void desplaza_la_lista_de_movimientos() {
        theActorInTheSpotlight().attemptsTo(
                DesplazarLista.hastaQueElContadorCambie()
        );
    }
}
