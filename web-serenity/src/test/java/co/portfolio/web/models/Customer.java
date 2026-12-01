package co.portfolio.web.models;

import java.util.Map;

public class Customer {
    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public Customer(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    /** Crea el cliente a partir de una fila de tabla Gherkin con columnas nombre | apellido | codigoPostal. */
    public static Customer fromRow(Map<String, String> row) {
        return new Customer(
                row.getOrDefault("nombre", ""),
                row.getOrDefault("apellido", ""),
                row.getOrDefault("codigoPostal", ""));
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPostalCode() { return postalCode; }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
