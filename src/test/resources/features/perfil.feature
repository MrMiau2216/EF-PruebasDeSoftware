# language: es
Característica: Cierre de sesión desde el perfil

  Antecedentes:
    Dado que Jaime está en la pantalla de login con el usuario "jaime"
    Y abre el perfil

  @perfil
  Escenario: Cerrar sesión regresa al login y el botón atrás no reingresa al dashboard
    Cuando cierra sesión desde el perfil
    Entonces debería ver la pantalla de login
    Cuando presiona el botón atrás del sistema
    Entonces no debería regresar al dashboard
