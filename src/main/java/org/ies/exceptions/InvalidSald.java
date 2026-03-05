package org.ies.exceptions;

public class InvalidSald extends Exception {
    private final String iban;

    public InvalidSald(double quantity, String iban) {
        super("La cuenta " + iban + " no tiene suficiente saldo.");
        this.iban = iban;
    }

    public InvalidSald(String message, String iban) {
        super(message);
        this.iban = iban;
    }
}
