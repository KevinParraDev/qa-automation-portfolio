Feature: Gestión de reservas (CRUD)
  Como recepcionista del hotel
  Quiero crear, consultar, modificar y eliminar reservas
  Para administrar la ocupación

  Background:
    * url baseUrl
    * def auth = callonce read('classpath:booker/helpers/get-token.feature')
    * def bookingSchema = read('classpath:booker/schemas/booking-schema.json')
    * def newBooking = read('classpath:booker/data/new-booking.json')

  @smoke @regresion
  Scenario: Crear una reserva y consultarla por su id
    Given path 'booking'
    And request newBooking
    When method post
    Then status 200
    And match response == { bookingid: '#number', booking: '#(bookingSchema)' }
    And match response.booking == newBooking
    * def id = response.bookingid

    Given path 'booking', id
    When method get
    Then status 200
    And match response == bookingSchema
    And match response == newBooking

  @regresion
  Scenario: Actualizar una reserva completa con token (PUT)
    * def created = call read('classpath:booker/helpers/create-booking.feature') { booking: '#(newBooking)' }
    * def updated = karate.merge(newBooking, { firstname: 'María', totalprice: 999, depositpaid: false })

    Given path 'booking', created.bookingid
    And cookie token = auth.token
    And request updated
    When method put
    Then status 200
    And match response == updated

  @regresion
  Scenario: Actualizar parcialmente una reserva con token (PATCH)
    * def created = call read('classpath:booker/helpers/create-booking.feature') { booking: '#(newBooking)' }

    Given path 'booking', created.bookingid
    And cookie token = auth.token
    And request { additionalneeds: 'Cama extra' }
    When method patch
    Then status 200
    And match response.additionalneeds == 'Cama extra'
    And match response.firstname == newBooking.firstname
    And match response.bookingdates == newBooking.bookingdates

  @regresion
  Scenario: Eliminar una reserva y comprobar que ya no existe
    * def created = call read('classpath:booker/helpers/create-booking.feature') { booking: '#(newBooking)' }

    Given path 'booking', created.bookingid
    And cookie token = auth.token
    When method delete
    # La API responde 201 en lugar de 200/204: documentado en BUG-001
    Then assert responseStatus >= 200 && responseStatus < 300

    Given path 'booking', created.bookingid
    When method get
    Then status 404

  @regresion
  Scenario: Filtrar reservas por nombre y apellido
    * def unique = 'QA' + java.lang.System.currentTimeMillis()
    * def booking = karate.merge(newBooking, { lastname: unique })
    * def created = call read('classpath:booker/helpers/create-booking.feature') { booking: '#(booking)' }

    Given path 'booking'
    And param firstname = booking.firstname
    And param lastname = unique
    When method get
    Then status 200
    And match each response == { bookingid: '#number' }
    And match response[*].bookingid contains created.bookingid

  @regresion @negativo
  Scenario: Actualizar sin token es rechazado
    * def created = call read('classpath:booker/helpers/create-booking.feature') { booking: '#(newBooking)' }

    Given path 'booking', created.bookingid
    And request newBooking
    When method put
    Then status 403

  @regresion @negativo
  Scenario: Consultar una reserva inexistente devuelve 404
    Given path 'booking', 999999999
    When method get
    Then status 404
