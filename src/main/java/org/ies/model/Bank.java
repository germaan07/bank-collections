package org.ies.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.ies.exceptions.AccountDontExist;
import org.ies.exceptions.CustomerDontExistWithNif;
import org.ies.exceptions.CustomerDontExistWithZipCode;
import org.ies.exceptions.InvalidSald;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
public class Bank {
    private String name;
    private List<Customer> customers;
    private Map<String, Account> accountsByIban;

    public boolean addBalance(String iban, Double quantity){
        for (Account a : accountsByIban.values()){
            if (a.isAccount(iban)){
                if (a.modifyBalance(quantity)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean existCustomerWithNif(String nif) throws CustomerDontExistWithNif {
        if (customers.contains(nif)){
            return true;
        }
        throw new CustomerDontExistWithNif(nif);
    }

    public boolean existCustomerWithZipCode(String zipCode) throws CustomerDontExistWithZipCode {
        for (Customer c : customers){
            if (c.getZipCode().equals(zipCode)){
                return true;
            }
        }
        throw new CustomerDontExistWithZipCode(zipCode);
    }


    public List<Account> getAccountsCustomer(String nif) throws CustomerDontExistWithNif {
        List<Account> accounts = new ArrayList<>();
        if (customers.contains(nif)){
            customers.get(customers.indexOf(nif));
        }

        for (Customer c : customers){
            if (existCustomerWithNif(nif)){
                if (accountsByIban.containsKey(nif)){
                    accounts.add(accountsByIban.get(nif));
                }
            }
        }
        if (!accounts.isEmpty()){
            return accounts;
        }
        return null;
    }

    public boolean modBalance(Double quantity, String iban) throws AccountDontExist {
        if (accountsByIban.containsKey(iban)) {
            if (accountsByIban.get(iban).correctSald(quantity)) {
                accountsByIban.get(iban).modifyBalance(-quantity);
                return true;
            }
        }
        throw new AccountDontExist(iban);
    }

    public boolean transference(Double quantity, String ibanOrigin, String ibanDestination) throws AccountDontExist, InvalidSald {
        if (accountsByIban.containsKey(ibanOrigin)) {
            if (accountsByIban.containsKey(ibanDestination)){
                var origin = accountsByIban.get(ibanOrigin);
                var destination = accountsByIban.get(ibanDestination);

                if (origin.correctSald(quantity)){
                    origin.modifyBalance(-quantity);
                    destination.modifyBalance(quantity);
                    return true;

                } else {
                    throw new InvalidSald("No hay saldo suficiente en la cuenta Origen.", ibanOrigin);
                }
            } else{
                throw new AccountDontExist("No existe la cuenta Destino", ibanDestination);
            }
        }
        throw new AccountDontExist("No existe la cuenta origen", ibanDestination);
    }

    public List<Account> getAccountsZipcode(String zipcode) throws CustomerDontExistWithZipCode {
        List<Account> accounts = new ArrayList<>();

        List<Customer> customersZipCode = customers.stream()
                .filter(customer -> customer.getZipCode().equals(zipcode))
                .toList();

        for (Customer customer : customersZipCode){
            Account a = accountsByIban.values().stream()
                    .filter(account -> account.getNif().equals(customer.getNif()));
            accounts.add(a);
        }
        if (!accounts.isEmpty()){
            return accounts;
        }

        throw new CustomerDontExistWithZipCode(zipcode);
    }
}

