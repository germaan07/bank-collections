package org.ies.exceptions;

public class AccountDontExist extends Exception {
    private final String iban;

    public AccountDontExist(String iban) {
        super("No existe la cuenta con el iban: " + iban);
        this.iban = iban;
    }

    public AccountDontExist(String message, String iban) {
        super(message);
        this.iban = iban;
    }
}
