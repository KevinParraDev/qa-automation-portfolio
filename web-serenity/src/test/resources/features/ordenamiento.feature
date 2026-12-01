# language: es
@web @ordenamiento
Característica: Ordenamiento del catálogo
  Como cliente
  Quiero ordenar los productos
  Para encontrar más rápido lo que busco

  @regresion
  Esquema del escenario: Ordenar por <criterio>
    Dado que Ana inició sesión como "standard_user"
    Cuando Ana ordena los productos por "<criterio>"
    Entonces Ana debería ver los productos ordenados por "<orden>"

    Ejemplos:
      | criterio            | orden              |
      | Name (A to Z)       | nombre ascendente  |
      | Name (Z to A)       | nombre descendente |
      | Price (low to high) | precio ascendente  |
      | Price (high to low) | precio descendente |
