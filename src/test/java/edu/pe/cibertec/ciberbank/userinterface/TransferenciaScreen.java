package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators de la pantalla de transferencia. */
public class TransferenciaScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {
    }

    public static final Target SPINNER_CUENTA_ORIGEN =
            Target.the("desplegable de cuenta origen").located(By.id(PAQUETE + "spn_cuenta_origen"));

    public static final Target SPINNER_BENEFICIARIO =
            Target.the("desplegable de beneficiario").located(By.id(PAQUETE + "spn_beneficiario"));

    public static final Target CAMPO_MONTO =
            Target.the("campo monto").located(By.id(PAQUETE + "inp_monto"));

    public static final Target CAMPO_CONCEPTO =
            Target.the("campo concepto").located(By.id(PAQUETE + "inp_concepto"));

    public static final Target SWITCH_PROGRAMAR =
            Target.the("switch programar transferencia").located(By.id(PAQUETE + "swt_programar"));

    public static final Target BLOQUE_FECHA =
            Target.the("bloque de fecha programada").located(By.id(PAQUETE + "bloque_fecha"));

    public static final Target CAMPO_FECHA =
            Target.the("campo fecha programada").located(By.id(PAQUETE + "inp_fecha"));

    public static final Target BOTON_CONTINUAR =
            Target.the("botón Continuar").located(By.id(PAQUETE + "btn_continuar"));

    public static final Target ERROR_TRANSFERENCIA =
            Target.the("mensaje de error de la transferencia").located(By.id(PAQUETE + "err_transferencia"));

    public static final Target SALDO_DISPONIBLE =
            Target.the("saldo disponible").located(By.id(PAQUETE + "lbl_saldo_disponible"));

    public static final Target CUENTA_DESTINO =
            Target.the("cuenta destino").located(By.id(PAQUETE + "lbl_cuenta_destino"));

    /** El texto real es "Nombre - Banco"; el escenario suele indicar solo el nombre. */
    public static Target opcionBeneficiario(String nombreParcial) {
        return Target.the("beneficiario: " + nombreParcial)
                .located(By.xpath("//android.widget.TextView[@resource-id='" + PAQUETE
                        + "lbl_spinner_opcion' and starts-with(@text,'" + nombreParcial + "')]"));
    }
}
