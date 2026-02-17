package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Account {
    private String iban;
    private String nif;
    private double balance;

    public boolean searchWithIban(String iban){
        if (iban.equals(iban)){
            return true;
        }
        return false;
    }

    public void modifyBalance(int quantity){
        balance = balance + quantity;
    }

    public void lessBalance(){
        System.out.println("No hay saldo suficiente");
    }

    public boolean correctSald(int quantity){
        var finalBalance = balance - quantity;
        if (finalBalance < 0){
            return false;
        }
        return true;
    }
}
