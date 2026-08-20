package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators del dashboard. */
public class DashboardScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private DashboardScreen() {
    }

    public static final Target SALUDO =
            Target.the("saludo de bienvenida").located(By.id(PAQUETE + "lbl_bienvenida"));

    public static final Target SALDO_PRINCIPAL =
            Target.the("saldo de la cuenta principal").located(By.id(PAQUETE + "lbl_saldo_principal"));

    public static final Target CUENTA_PRINCIPAL =
            Target.the("cuenta principal").located(By.id(PAQUETE + "lbl_cuenta_principal"));

    public static final Target LISTA_CUENTAS =
            Target.the("lista de cuentas").located(By.id(PAQUETE + "lst_cuentas"));

    public static final Target BOTON_MENU =
            Target.the("botón del menú lateral").located(By.id(PAQUETE + "btn_menu"));

    // Accesos rápidos
    public static final Target BOTON_TRANSFERIR =
            Target.the("acceso rápido transferir").located(By.id(PAQUETE + "btn_transferir"));

    public static final Target BOTON_MOVIMIENTOS =
            Target.the("acceso rápido movimientos").located(By.id(PAQUETE + "btn_movimientos"));

    public static final Target BOTON_SERVICIOS =
            Target.the("acceso rápido servicios").located(By.id(PAQUETE + "btn_servicios"));

    public static final Target BOTON_BENEFICIARIOS =
            Target.the("acceso rápido beneficiarios").located(By.id(PAQUETE + "btn_beneficiarios"));

    // Menú lateral
    public static final Target BOTON_NAV_TRANSFERENCIAS =
            Target.the("menú: transferencias").located(By.id(PAQUETE + "btn_nav_transferencias"));

    public static final Target BOTON_NAV_MOVIMIENTOS =
            Target.the("menú: movimientos").located(By.id(PAQUETE + "btn_nav_movimientos"));

    public static final Target BOTON_NAV_SERVICIOS =
            Target.the("menú: servicios").located(By.id(PAQUETE + "btn_nav_servicios"));

    public static final Target BOTON_NAV_BENEFICIARIOS =
            Target.the("menú: beneficiarios").located(By.id(PAQUETE + "btn_nav_beneficiarios"));

    public static final Target BOTON_NAV_PERFIL =
            Target.the("menú: perfil").located(By.id(PAQUETE + "btn_nav_perfil"));
}
