package co.portfolio.mobile.models;

import java.util.Map;

public record ShippingAddress(String fullName, String address, String city, String zipCode, String country) {

    /** Columnas: nombre | direccion | ciudad | codigoPostal | pais */
    public static ShippingAddress fromRow(Map<String, String> row) {
        return new ShippingAddress(row.get("nombre"), row.get("direccion"), row.get("ciudad"),
                row.get("codigoPostal"), row.get("pais"));
    }

    @Override
    public String toString() {
        return fullName + ", " + city;
    }
}
