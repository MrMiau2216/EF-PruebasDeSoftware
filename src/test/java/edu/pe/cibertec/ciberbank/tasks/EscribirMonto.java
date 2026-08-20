package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;

public class EscribirMonto implements Task {

    private final double monto;

    public EscribirMonto(double monto) {
        this.monto = monto;
    }

    public static EscribirMonto con(double monto) {
        return new EscribirMonto(monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(formatearMonto(monto)).into(TransferenciaScreen.CAMPO_MONTO)
        );
    }

    // Cucumber entrega {double}: 3500 -> 3500.0, 100.00 -> 100.0, 250.50 -> 250.5. Se conservan
    // dos decimales solo cuando el monto realmente los tiene.
    private String formatearMonto(double monto) {
        if (monto == Math.floor(monto)) {
            return String.valueOf((long) monto);
        }
        // Locale.US fuerza el punto decimal: el locale del sistema (p.ej. español) usaria coma.
        return String.format(java.util.Locale.US, "%.2f", monto);
    }
}
