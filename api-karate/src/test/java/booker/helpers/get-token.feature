@ignore
Feature: Obtener un token de autenticación (reutilizable con call / callonce)

  Scenario: Generar token
    Given url baseUrl
    And path 'auth'
    And request { username: '#(adminUser)', password: '#(adminPassword)' }
    When method post
    Then status 200
    And match response == { token: '#string' }
    * def token = response.token
