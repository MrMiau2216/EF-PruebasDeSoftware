# language: es
Característica: Consulta de movimientos

  Antecedentes:
    Dado que Jaime está en la pantalla de login con el usuario "jaime"
    Y abre la pantalla de movimientos

  @movimientos
  Escenario: Cargar más movimientos desplazando la lista
    Entonces debería ver el contador "Mostrando 15 de 32 movimientos"
    Cuando desplaza la lista de movimientos
    Entonces debería ver el contador "Mostrando 30 de 32 movimientos"
