package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Account {
    private String iban;
    private String nif;
    private double balance;

    public boolean isAccount(String iban){
        return this.iban.equals(iban);
    }

    public void modifyBalance(int quantity){
        balance = balance + quantity;
    }

    public void lessBalance(){
        System.out.println("No hay saldo suficiente");
    }

    public boolean correctSald(int quantity){
        var finalBalance = balance - quantity;
        return !(finalBalance < 0);
    }
}
