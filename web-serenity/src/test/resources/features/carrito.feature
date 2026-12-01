# language: es
@web @carrito
Característica: Carrito de compras
  Como cliente
  Quiero agregar y quitar productos del carrito
  Para decidir qué voy a comprar

  Antecedentes:
    Dado que Ana inició sesión como "standard_user"

  @smoke
  Escenario: Agregar productos actualiza el contador del carrito
    Cuando Ana agrega al carrito los productos:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    Entonces el carrito de Ana debería mostrar 2 productos

  @regresion
  Escenario: Quitar el único producto deja el carrito vacío
    Dado que Ana agregó al carrito el producto "Sauce Labs Backpack"
    Cuando Ana quita del carrito el producto "Sauce Labs Backpack"
    Entonces el carrito de Ana debería estar vacío
