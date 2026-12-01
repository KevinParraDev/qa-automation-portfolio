package co.portfolio.mobile.models;

import java.util.Map;

public record PaymentCard(String holder, String number, String expiration, String securityCode) {

    /** Columnas: titular | numero | vencimiento | cvv */
    public static PaymentCard fromRow(Map<String, String> row) {
        return new PaymentCard(row.get("titular"), row.get("numero"), row.get("vencimiento"), row.get("cvv"));
    }

    @Override
    public String toString() {
        return "tarjeta terminada en " + number.substring(number.length() - 4);
    }
}
