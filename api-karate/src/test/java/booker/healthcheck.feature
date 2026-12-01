Feature: Disponibilidad de la API

  @smoke
  Scenario: El servicio responde al healthcheck
    Given url baseUrl
    And path 'ping'
    When method get
    Then status 201
