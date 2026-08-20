package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.MensajeDeErrorVisible;
import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class LoginStepDefinitions {

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cierraEscenario() {
        // Cucumber ejecuta el @After de todas las clases de step definitions en cada escenario
        // (aqui y en TransferenciaStepDefinitions). La segunda llamada a drawTheCurtain() falla
        // porque el telon ya esta bajado, asi que se ignora ese caso puntual.
        try {
            OnStage.drawTheCurtain();
        } catch (Exception yaEstabaCerrado) {
            // ignorado: el telon ya fue bajado por otra clase de step definitions
        }
    }

    @Dado("que {word} está en la pantalla de login")
    public void que_esta_en_la_pantalla_de_login(String actor) {
        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre()
        );
    }

    @Cuando("ingresa el usuario {string} y la contraseña {string}")
    public void ingresa_el_usuario_y_la_contrasena(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.con(usuario, clave)
        );
    }

    @Entonces("debería ver el saludo {string}")
    public void deberia_ver_el_saludo(String saludo) {
        theActorInTheSpotlight().should(
                seeThat("el saludo del dashboard", TextoDe.el(DashboardScreen.SALUDO), is(saludo))
        );
    }

    @Y("el saldo mostrado debería ser {string}")
    public void el_saldo_mostrado_deberia_ser(String saldo) {
        theActorInTheSpotlight().should(
                seeThat("el saldo de la cuenta principal", TextoDe.el(DashboardScreen.SALDO_PRINCIPAL), is(saldo))
        );
    }

    @Entonces("debería ver el mensaje de error {string}")
    public void deberia_ver_el_mensaje_de_error(String mensaje) {
        // Compartido con transferencia.feature: resuelve contra err_login o err_transferencia,
        // el que esté visible. No declarar este paso en TransferenciaStepDefinitions también.
        theActorInTheSpotlight().should(
                seeThat("el mensaje de error visible", MensajeDeErrorVisible.elQueEsteVisible(), is(mensaje))
        );
    }

    @Entonces("debería ver el mensaje de error {string} en el campo {string}")
    public void deberia_ver_el_mensaje_de_error_en_el_campo(String mensaje, String campo) {
        Target campoDeError = "usuario".equals(campo) ? LoginScreen.ERROR_USUARIO : LoginScreen.ERROR_CLAVE;
        theActorInTheSpotlight().should(
                seeThat("el mensaje de error del campo " + campo, TextoDe.el(campoDeError), is(mensaje))
        );
    }
}
