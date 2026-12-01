# language: es
@movil @login
Característica: Inicio de sesión en la app
  Como cliente
  Quiero iniciar sesión desde el menú de la app
  Para poder comprar

  Antecedentes:
    Dado que Ana abre la app

  @smoke
  Escenario: Inicio de sesión exitoso
    Cuando Ana inicia sesión con usuario "bod@example.com" y clave "10203040"
    Entonces Ana debería ver el catálogo "Products"

  @regresion @negativo
  Escenario: El usuario es obligatorio
    Cuando Ana inicia sesión con usuario "" y clave "10203040"
    Entonces Ana debería ver el error de usuario "Username is required"

  @regresion @negativo
  Escenario: La clave es obligatoria
    Cuando Ana inicia sesión con usuario "bod@example.com" y clave ""
    Entonces Ana debería ver el error de clave "Password is required"
