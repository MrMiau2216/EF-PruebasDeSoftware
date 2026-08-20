package edu.pe.cibertec.ciberbank.questions;

import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/**
 * "debería ver el mensaje de error" lo comparten login.feature y transferencia.feature:
 * responde el texto del contenedor de error que esté visible en cada caso.
 */
public class MensajeDeErrorVisible implements Question<String> {

    public static MensajeDeErrorVisible elQueEsteVisible() {
        return new MensajeDeErrorVisible();
    }

    @Override
    public String answeredBy(Actor actor) {
        if (actor.asksFor(EstaVisible.el(TransferenciaScreen.ERROR_TRANSFERENCIA))) {
            return TextoDe.el(TransferenciaScreen.ERROR_TRANSFERENCIA).answeredBy(actor);
        }
        return TextoDe.el(LoginScreen.ERROR_LOGIN).answeredBy(actor);
    }
}
