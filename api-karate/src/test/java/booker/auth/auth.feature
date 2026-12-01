Feature: Autenticación
  Como integrador de la API
  Quiero obtener un token con mis credenciales
  Para poder modificar y eliminar reservas

  Background:
    * url baseUrl
    * path 'auth'

  @smoke
  Scenario: Credenciales válidas devuelven un token
    Given request { username: '#(adminUser)', password: '#(adminPassword)' }
    When method post
    Then status 200
    And match response == { token: '#string' }
    And match response.token == '#regex [a-z0-9]+'

  @regresion @negativo
  Scenario Outline: No se entrega token cuando <caso>
    Given request { username: '<usuario>', password: '<clave>' }
    When method post
    # El código de estado se valida aparte en known-bugs.feature (BUG-003)
    Then match response.token == '#notpresent'
    And match response.reason == 'Bad credentials'

    Examples:
      | caso                        | usuario | clave       |
      | la clave es incorrecta      | admin   | incorrecta  |
      | el usuario no existe        | nadie   | password123 |
      | los campos están vacíos     |         |             |
      | la clave difiere en mayúsc. | admin   | PASSWORD123 |
