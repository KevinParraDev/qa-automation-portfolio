Feature: Creación de reservas con distintos datos (data-driven)
  Los datos vienen de data/bookings.json e incluyen valores límite del precio.

  Background:
    * url baseUrl

  @regresion
  Scenario Outline: Crear reserva: <caso>
    * def booking =
      """
      {
        firstname: '#(firstname)',
        lastname: '#(lastname)',
        totalprice: '#(totalprice)',
        depositpaid: '#(depositpaid)',
        bookingdates: { checkin: '#(checkin)', checkout: '#(checkout)' },
        additionalneeds: '#(additionalneeds)'
      }
      """
    Given path 'booking'
    And request booking
    When method post
    Then status 200
    And match response.booking == booking

    Examples:
      | read('classpath:booker/data/bookings.json') |
