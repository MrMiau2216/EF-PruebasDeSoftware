package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators de la pantalla de movimientos. */
public class MovimientosScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private MovimientosScreen() {
    }

    public static final Target CAMPO_FECHA_DESDE =
            Target.the("campo fecha desde").located(By.id(PAQUETE + "inp_fecha_desde"));

    public static final Target CAMPO_FECHA_HASTA =
            Target.the("campo fecha hasta").located(By.id(PAQUETE + "inp_fecha_hasta"));

    public static final Target BOTON_FILTRAR =
            Target.the("botón filtrar").located(By.id(PAQUETE + "btn_filtrar"));

    public static final Target BOTON_LIMPIAR =
            Target.the("botón limpiar filtro").located(By.id(PAQUETE + "btn_limpiar"));

    public static final Target TOTAL_MOVIMIENTOS =
            Target.the("contador de movimientos").located(By.id(PAQUETE + "lbl_total_movimientos"));

    public static final Target SIN_MOVIMIENTOS =
            Target.the("mensaje sin movimientos").located(By.id(PAQUETE + "lbl_sin_movimientos"));

    public static final Target LISTA_MOVIMIENTOS =
            Target.the("lista de movimientos").located(By.id(PAQUETE + "lst_movimientos"));
}
