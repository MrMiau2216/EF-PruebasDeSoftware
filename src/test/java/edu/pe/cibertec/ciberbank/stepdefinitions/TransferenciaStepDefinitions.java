package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.CerrarSesionSiHayUnaActiva;
import edu.pe.cibertec.ciberbank.tasks.ConfirmarTransferencia;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.tasks.RealizarTransferencia;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class TransferenciaStepDefinitions {

    private static final String CLAVE = "Cibertec123";

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        // Ver el comentario en LoginStepDefinitions: el @After de todas las clases de step
        // definitions se ejecuta en cada escenario y el segundo drawTheCurtain() falla.
        try {
            OnStage.drawTheCurtain();
        } catch (Exception yaEstabaCerrado) {
            // ignorado: el telon ya fue bajado por otra clase de step definitions
        }
    }

    @Dado("que {word} inició sesión con el usuario {string}")
    public void que_inicio_sesion_con_el_usuario(String actor, String usuario) {
        // Si el Antecedentes ya dejó a jaime en el dashboard, hay que cerrar esa sesión antes
        // de entrar con otro usuario: la app no vuelve al login por si sola.
        theActorCalled(actor).attemptsTo(
                CerrarSesionSiHayUnaActiva.laHay(),
                IniciarSesion.con(usuario, CLAVE)
        );
    }

    @Cuando("transfiere {double} al beneficiario {string}")
    public void transfiere_al_beneficiario(double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                RealizarTransferencia.con(monto, beneficiario)
        );
    }

    @Cuando("intenta transferir {double} al beneficiario {string}")
    public void intenta_transferir_al_beneficiario(double monto, String beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                RealizarTransferencia.con(monto, beneficiario)
        );
    }

    @Y("acepta el diálogo de confirmación")
    public void acepta_el_dialogo_de_confirmacion() {
        theActorInTheSpotlight().attemptsTo(
                ConfirmarTransferencia.aceptandoElDialogo()
        );
    }

    @Entonces("debería ver un número de operación generado")
    public void deberia_ver_un_numero_de_operacion_generado() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ConfirmacionScreen.LBL_NUMERO_OPERACION).isDisplayed(),
                Ensure.that(TextoDe.el(ConfirmacionScreen.LBL_NUMERO_OPERACION)).isNotEqualTo("")
        );
    }

    @Y("el saldo debería quedar en {string}")
    public void el_saldo_deberia_quedar_en(String saldo) {
        theActorInTheSpotlight().should(
                seeThat("el saldo actualizado en la constancia", TextoDe.el(ConfirmacionScreen.LBL_SALDO_ACTUALIZADO), is(saldo))
        );
    }
}
