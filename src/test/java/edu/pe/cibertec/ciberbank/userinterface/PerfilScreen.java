package edu.pe.cibertec.ciberbank.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Locators de la pantalla de perfil. */
public class PerfilScreen {

    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private PerfilScreen() {
    }

    public static final Target LBL_PERFIL_NOMBRE =
            Target.the("nombre del perfil").located(By.id(PAQUETE + "lbl_perfil_nombre"));

    public static final Target LBL_PERFIL_USUARIO =
            Target.the("usuario del perfil").located(By.id(PAQUETE + "lbl_perfil_usuario"));

    public static final Target LBL_PERFIL_CORREO =
            Target.the("correo del perfil").located(By.id(PAQUETE + "lbl_perfil_correo"));

    public static final Target LBL_PERFIL_TELEFONO =
            Target.the("teléfono del perfil").located(By.id(PAQUETE + "lbl_perfil_telefono"));

    public static final Target SWITCH_NOTIFICACIONES =
            Target.the("switch de notificaciones").located(By.id(PAQUETE + "swt_notificaciones"));

    public static final Target CAMPO_CLAVE_ACTUAL =
            Target.the("campo contraseña actual").located(By.id(PAQUETE + "inp_clave_actual"));

    public static final Target CAMPO_CLAVE_NUEVA =
            Target.the("campo contraseña nueva").located(By.id(PAQUETE + "inp_clave_nueva"));

    public static final Target CAMPO_CLAVE_CONFIRMAR =
            Target.the("campo confirmar contraseña").located(By.id(PAQUETE + "inp_clave_confirmar"));

    public static final Target ERROR_CLAVE =
            Target.the("error de cambio de clave").located(By.id(PAQUETE + "err_clave"));

    public static final Target LBL_CLAVE_ACTUALIZADA =
            Target.the("mensaje clave actualizada").located(By.id(PAQUETE + "lbl_clave_actualizada"));

    public static final Target BOTON_CAMBIAR_CLAVE =
            Target.the("botón cambiar clave").located(By.id(PAQUETE + "btn_cambiar_clave"));

    public static final Target BOTON_TERMINOS =
            Target.the("botón términos y condiciones").located(By.id(PAQUETE + "btn_terminos"));

    public static final Target BOTON_CERRAR_SESION =
            Target.the("botón cerrar sesión").located(By.id(PAQUETE + "btn_cerrar_sesion"));
}
