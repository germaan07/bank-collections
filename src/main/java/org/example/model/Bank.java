package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
public class Bank {
    private String name;
    private List<Customer> customers;
    private Map<String, Account> accountsByIban;

    public void addBalance(String iban, int quantity){
        for (Account a : accountsByIban.values()){
            if (a.searchWithIban(iban)){
                a.modifyBalance(quantity);
            }
        }
    }

    public boolean existCustomerWithNif(String nif){
        for (Customer c : customers){
            if (c.getNif().equals(nif)){
                return true;
            }
        }
        return false;
    }
    public boolean existCustomerWithZipCode(String zipCode){
        for (Customer c : customers){
            if (c.getZipCode().equals(zipCode)){
                return true;
            }
        }
        return false;
    }


    public List<Account> getAccountsCustomer(String nif){
        List<Account> accounts = new ArrayList<>();
        for (Customer c : customers){
            if (existCustomerWithNif(nif)){
                for (Account a : accountsByIban.values()){
                    if (a.getNif().equals(nif)){
                        accounts.add(a);
                    }
                }
            }
        }
        if (!accounts.isEmpty()){
            return accounts;
        }
        return null;
    }

    public void modBalance(int quantity, String iban){
        Account account = null;
        for (Account a : accountsByIban.values()){
            if (a.searchWithIban(iban)){
                account = a;
                if (a.correctSald(quantity)){
                    a.modifyBalance(-quantity);
                } else {
                    a.lessBalance();
                }
            }
        }
        if (account == null){
            System.out.println("No existe la cuenta");
        }
    }

    public void transference(int quantity, String ibanOrigin, String ibanDestination){
        for (Account a : accountsByIban.values()){
            if (a.searchWithIban(ibanOrigin)){
                for (Account a2 : accountsByIban.values()){
                    if (a2.searchWithIban(ibanDestination)){
                        if (a.correctSald(quantity)){
                            a.modifyBalance(-quantity);
                            a2.modifyBalance(quantity);
                        } else {
                            System.out.println("No hay saldo suficiente en origen");
                        }
                    } else{
                        System.out.println("No existe la cuenta destino");
                    }
                }
            } else {
                System.out.println("No existe la cuenta origen");
            }
        }
    }

    public List<Account> getAccountsZipcode(String zipcode) {
        List<Account> accounts = new ArrayList<>();
        for (Customer c : customers){
            if (existCustomerWithZipCode(zipcode)){
                for (Account a : accountsByIban.values()){
                    if (a.getNif().equals(c.getNif())){
                        accounts.add(a);
                    }
                }
            }
        }
        if (!accounts.isEmpty()){
            return accounts;
        }
        return null;
    }
}

