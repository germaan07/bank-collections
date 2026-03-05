package org.ies.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;

@Data
@AllArgsConstructor
@Log4j
public class Account {
    private String iban;
    private String nif;
    private Double balance;

    public boolean isAccount(String iban){
        return this.iban.equals(iban);
    }

    public boolean modifyBalance(Double quantity){
        if (quantity == null){
            return false;
        }
        balance = balance + quantity;
        return true;
    }

    public boolean correctSald(Double quantity){
        var finalBalance = balance - quantity;
        return !(finalBalance < 0);
    }

    public boolean getAccountWithNif(String nif){
        if (this.nif.equals(nif)){
            return true;
        }
        return false;
    }
}
