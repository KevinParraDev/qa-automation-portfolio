# language: es
@web @checkout
Característica: Compra de productos
  Como cliente
  Quiero pagar los productos de mi carrito
  Para recibirlos en mi casa

  Antecedentes:
    Dado que Ana inició sesión como "standard_user"
    Y que Ana agregó al carrito el producto "Sauce Labs Backpack"

  @smoke @e2e
  Escenario: Compra completa exitosa
    Cuando Ana finaliza la compra con los datos de envío:
      | nombre | apellido | codigoPostal |
      | Ana    | Pruebas  | 050001       |
    Entonces Ana debería ver la confirmación "Thank you for your order!"

  @regresion @negativo
  Esquema del escenario: No se puede continuar sin <campo>
    Cuando Ana intenta continuar la compra con los datos de envío:
      | nombre   | apellido   | codigoPostal   |
      | <nombre> | <apellido> | <codigoPostal> |
    Entonces Ana debería ver en el checkout el error "<mensaje>"

    Ejemplos:
      | campo         | nombre | apellido | codigoPostal | mensaje                  |
      | nombre        |        | Pruebas  | 050001       | First Name is required   |
      | apellido      | Ana    |          | 050001       | Last Name is required    |
      | código postal | Ana    | Pruebas  |              | Postal Code is required  |
