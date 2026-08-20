package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators de la confirmación (resumen) y de la constancia final de la transferencia. */
public class ConfirmacionScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private ConfirmacionScreen() {
    }

    // Resumen (ConfirmacionActivity)
    public static final Target RESUMEN_ORIGEN =
            Target.the("resumen: cuenta origen").located(By.id(PAQUETE + "lbl_resumen_origen"));

    public static final Target RESUMEN_DESTINO =
            Target.the("resumen: destino").located(By.id(PAQUETE + "lbl_resumen_destino"));

    public static final Target RESUMEN_CUENTA_DESTINO =
            Target.the("resumen: cuenta destino").located(By.id(PAQUETE + "lbl_resumen_cuenta_destino"));

    public static final Target RESUMEN_FECHA =
            Target.the("resumen: fecha").located(By.id(PAQUETE + "lbl_resumen_fecha"));

    public static final Target RESUMEN_CONCEPTO =
            Target.the("resumen: concepto").located(By.id(PAQUETE + "lbl_resumen_concepto"));

    public static final Target RESUMEN_MONTO =
            Target.the("resumen: monto").located(By.id(PAQUETE + "lbl_resumen_monto"));

    public static final Target BOTON_CONFIRMAR =
            Target.the("botón Confirmar").located(By.id(PAQUETE + "btn_confirmar"));

    public static final Target BOTON_VOLVER =
            Target.the("botón Volver").located(By.id(PAQUETE + "btn_volver"));

    public static final Target BOTON_ACEPTAR_DIALOGO =
            Target.the("botón Aceptar del diálogo nativo").located(By.id("android:id/button1"));

    // Constancia (ConstanciaActivity)
    public static final Target LBL_OPERACION_EXITOSA =
            Target.the("mensaje operación exitosa").located(By.id(PAQUETE + "lbl_operacion_exitosa"));

    public static final Target LBL_NUMERO_OPERACION =
            Target.the("número de operación").located(By.id(PAQUETE + "lbl_numero_operacion"));

    public static final Target LBL_CONSTANCIA_DESTINO =
            Target.the("constancia: destino").located(By.id(PAQUETE + "lbl_constancia_destino"));

    public static final Target LBL_CONSTANCIA_MONTO =
            Target.the("constancia: monto").located(By.id(PAQUETE + "lbl_constancia_monto"));

    public static final Target LBL_CONSTANCIA_FECHA =
            Target.the("constancia: fecha").located(By.id(PAQUETE + "lbl_constancia_fecha"));

    public static final Target LBL_SALDO_ACTUALIZADO =
            Target.the("saldo actualizado").located(By.id(PAQUETE + "lbl_saldo_actualizado"));

    public static final Target BOTON_IR_INICIO =
            Target.the("botón Ir al inicio").located(By.id(PAQUETE + "btn_ir_inicio"));
}
