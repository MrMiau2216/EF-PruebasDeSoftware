package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.ArrayList;
import java.util.List;

public class IniciarSesion implements Task {

    private final String usuario;
    private final String clave;

    public IniciarSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IniciarSesion con(String usuario, String clave) {
        return new IniciarSesion(usuario, clave);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        List<Performable> pasos = new ArrayList<>();
        // sendKeys("") falla en UiAutomator2: solo se escribe si el valor no esta vacio.
        if (!usuario.isEmpty()) {
            pasos.add(Enter.theValue(usuario).into(LoginScreen.CAMPO_USUARIO));
        }
        if (!clave.isEmpty()) {
            pasos.add(Enter.theValue(clave).into(LoginScreen.CAMPO_CLAVE));
        }
        pasos.add(OcultarTeclado.siEstaAbierto());
        pasos.add(Click.on(LoginScreen.BOTON_INGRESAR));
        actor.attemptsTo(pasos.toArray(new Performable[0]));
    }
}
