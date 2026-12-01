# language: es
@web @login
Característica: Inicio de sesión en Swag Labs
  Como cliente de la tienda
  Quiero iniciar sesión con mi cuenta
  Para poder comprar productos

  Antecedentes:
    Dado que Ana abre la tienda

  @smoke
  Escenario: Inicio de sesión exitoso
    Cuando Ana inicia sesión con usuario "standard_user" y clave "secret_sauce"
    Entonces Ana debería ver el catálogo con el título "Products"

  @regresion @negativo
  Esquema del escenario: Inicio de sesión rechazado: <caso>
    Cuando Ana inicia sesión con usuario "<usuario>" y clave "<clave>"
    Entonces Ana debería ver un mensaje de error que contiene "<mensaje>"

    Ejemplos:
      | caso              | usuario         | clave        | mensaje              |
      | usuario bloqueado | locked_out_user | secret_sauce | locked out           |
      | clave incorrecta  | standard_user   | incorrecta   | do not match         |
      | usuario vacío     |                 | secret_sauce | Username is required |
      | clave vacía       | standard_user   |              | Password is required |
