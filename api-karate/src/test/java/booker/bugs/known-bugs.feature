@bug
Feature: Defectos conocidos de la API
  Cada escenario valida el comportamiento ESPERADO. Fallan mientras el defecto exista.
  Están excluidos de la ejecución normal; para correrlos:
  mvn test -Dkarate.options="--tags @bug"

  Background:
    * url baseUrl
    * def auth = callonce read('classpath:booker/helpers/get-token.feature')
    * def newBooking = read('classpath:booker/data/new-booking.json')

  Scenario: BUG-001 - DELETE debería responder 200 o 204, no 201
    * def created = call read('classpath:booker/helpers/create-booking.feature') { booking: '#(newBooking)' }
    Given path 'booking', created.bookingid
    And cookie token = auth.token
    When method delete
    Then match [200, 204] contains responseStatus

  Scenario: BUG-002 - No se debería aceptar una salida anterior a la entrada
    * def invalid = karate.merge(newBooking, { bookingdates: { checkin: '2027-01-15', checkout: '2027-01-10' } })
    Given path 'booking'
    And request invalid
    When method post
    Then status 400

  Scenario: BUG-003 - Credenciales inválidas deberían responder 401
    Given path 'auth'
    And request { username: 'admin', password: 'incorrecta' }
    When method post
    Then status 401
