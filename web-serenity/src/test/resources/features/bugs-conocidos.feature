# language: es
@web @bug
Característica: Defectos conocidos en la web
  Estos escenarios validan el comportamiento ESPERADO y fallan mientras el defecto exista.
  Se ejecutan con: ./gradlew test -Dcucumber.filter.tags="@bug"

  Escenario: BUG-004 - El ordenamiento funciona con problem_user
    Dado que Ana inició sesión como "problem_user"
    Cuando Ana ordena los productos por "Name (Z to A)"
    Entonces Ana debería ver los productos ordenados por "nombre descendente"
