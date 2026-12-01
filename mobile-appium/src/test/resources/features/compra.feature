# language: es
@movil @compra
Característica: Compra desde la app
  Como cliente
  Quiero agregar productos al carrito y pagarlos
  Para recibirlos en mi casa

  Antecedentes:
    Dado que Ana inició sesión en la app

  @smoke
  Escenario: Agregar varias unidades de un producto que requiere scroll
    Cuando Ana agrega 2 unidades del producto "Sauce Labs Fleece Jacket" al carrito
    Entonces el carrito de Ana debería mostrar 2 productos

  @regresion
  Escenario: El carrito se conserva al volver de segundo plano
    Cuando Ana agrega 1 unidad del producto "Sauce Labs Backpack" al carrito
    Y Ana envía la app a segundo plano por 3 segundos
    Entonces el carrito de Ana debería mostrar 1 producto

  @regresion @e2e
  Escenario: Compra completa con envío y pago
    Cuando Ana agrega 1 unidad del producto "Sauce Labs Backpack" al carrito
    Y Ana va al checkout desde el carrito
    Y Ana ingresa la dirección de envío:
      | nombre      | direccion     | ciudad   | codigoPostal | pais     |
      | Ana Pruebas | Calle 10 # 43 | Medellín | 050001       | Colombia |
    Y Ana paga con la tarjeta:
      | titular     | numero           | vencimiento | cvv |
      | Ana Pruebas | 4111111111111111 | 03/30       | 123 |
    Y Ana confirma la orden
    Entonces Ana debería ver la pantalla "Checkout Complete"
