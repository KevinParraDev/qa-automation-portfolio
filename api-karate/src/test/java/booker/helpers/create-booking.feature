@ignore
Feature: Crear una reserva (reutilizable)
  Recibe la variable "booking" y devuelve "bookingid".

  Scenario: Crear reserva
    Given url baseUrl
    And path 'booking'
    And request booking
    When method post
    Then status 200
    * def bookingid = response.bookingid
