package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

/**
 * Encapsula todo el flujo previo a pulsar Continuar: abrir transferencias desde el dashboard,
 * elegir el beneficiario y escribir el monto. Los escenarios de éxito y de rechazo comparten
 * exactamente estos mismos pasos.
 */
public class RealizarTransferencia implements Task {

    private final double monto;
    private final String beneficiario;

    private RealizarTransferencia(double monto, String beneficiario) {
        this.monto = monto;
        this.beneficiario = beneficiario;
    }

    public static RealizarTransferencia con(double monto, String beneficiario) {
        return new RealizarTransferencia(monto, beneficiario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                AbrirTransferencia.desdeElDashboard(),
                SeleccionarBeneficiario.llamado(beneficiario),
                EscribirMonto.con(monto),
                Clear.field(TransferenciaScreen.CAMPO_CONCEPTO),
                Enter.theValue("Pago de prueba").into(TransferenciaScreen.CAMPO_CONCEPTO),
                OcultarTeclado.siEstaAbierto(),
                Click.on(TransferenciaScreen.BOTON_CONTINUAR)
        );
    }
}
