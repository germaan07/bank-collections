package org.ies.tierno.model;

import org.ies.exceptions.AccountDontExist;
import org.ies.model.Account;
import org.ies.model.Bank;
import org.ies.model.Customer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankTests {
    @Test
    public void addBalanceTest(){
        // Preparación
        Bank bank = createTestBank();
        // Ejecución
        boolean works = bank.addBalance("1A", 100.0);

        // Aserciones
        Assertions.assertTrue(works);
    }

    @Test
    public void existCustomerWithNifTest(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.existCustomerWithNif("1A");
        boolean works2 = bank.existCustomerWithNif("1V");

        // Aserciones
        Assertions.assertTrue(works);
        Assertions.assertFalse(works2);
    }

    @Test
    public void existCustomerWithZipCodeTest(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.existCustomerWithZipCode("28041");

        // Aserciones
        Assertions.assertTrue(works);
    }

    @Test
    public void existCustomerWithZipCodeTestFalse(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.existCustomerWithZipCode("28031");

        // Aserciones
        Assertions.assertFalse(works);
    }

    @Test
    public void getAccountsCustomerTest(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        Set<Account> accounts = new HashSet<>(bank.getAccountsCustomer("1A"));
        Set<Account> as = Set.of(
                new Account("1A", "1A", 100000.0),
                new Account("1B", "1A", 1000000.0)
        );

        // Aserciones
        assertEquals(as, accounts);
    }

    @Test
    public void modBalance(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.modBalance(100.0, "4D");

        // Aserciones
        Assertions.assertTrue(works);
    }

    @Test
    public void modBalanceTestFalse(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.modBalance(100.0, "6D");

        // Aserciones
        Assertions.assertFalse(works);
    }

    @Test
    public void transferTest() throws AccountDontExist {
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.transference(100.0, "4D", "1A");

        // Aserciones
        Assertions.assertTrue(works);
    }

    @Test
    public void transferTestFalseInvalidOriginIban() throws AccountDontExist {
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.transference(100.0, "5D", "1A");

        // Aserciones
        Assertions.assertFalse(works);
    }

    @Test
    public void transferTestFalseInvalidDestinationIban() throws AccountDontExist {
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.transference(100.0, "4D", "1S");

        // Aserciones
        Assertions.assertTrue(works);
    }

    @Test
    public void transferTestFalseInvalidQuantity() throws AccountDontExist {
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.transference(1000000.0, "5D", "1A");

        // Aserciones
        Assertions.assertFalse(works);
    }





    @Test
    public void addBalanceTestNullIban(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.addBalance(null, 100.0);

        // Aserciones
        Assertions.assertFalse(works);
    }
    @Test
    public void addBalanceTestNullBalance(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.addBalance("1A", null);

        // Aserciones
        Assertions.assertFalse(works);
    }

    @Test
    public void addBalanceTestNull(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.addBalance(null, null);

        // Aserciones
        Assertions.assertFalse(works);
    }

    @Test
    public void existCustomerWithNifTestNull(){
        // Preparación
        Bank bank = createTestBank();
        // Ejecución
        boolean works = bank.existCustomerWithNif(null);

        // Aserciones
        Assertions.assertFalse(works);
    }

    @Test
    public void existCustomerWithZipCodeTestNull(){
        // Preparación
        Bank bank = createTestBank();
        // Ejecución
        boolean works = bank.existCustomerWithZipCode(null);

        // Aserciones
        Assertions.assertFalse(works);
    }

    @Test
    public void getAccountsCustomerTestNullNif(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        List<Account> accounts = bank.getAccountsCustomer(null);

        // Aserciones
        Assertions.assertNull(accounts);
    }

    @Test
    public void getAccountsCustomerTestNullAccounts(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        List<Account> accounts = bank.getAccountsCustomer("5T");

        // Aserciones
        Assertions.assertNull(accounts);
    }

    @Test
    public void modBalanceTestNullQuantity(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.modBalance(null, "4D");

        // Aserciones
        Assertions.assertFalse(works);
    }
    @Test
    public void modBalanceTestNullIban(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.modBalance(100.0, null);

        // Aserciones
        Assertions.assertFalse(works);
    }

    @Test
    public void modBalanceTestNull(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.modBalance(null, null);

        // Aserciones
        Assertions.assertFalse(works);
    }

    @Test
    public void modBalanceTestInvalidQuantity(){
        // Preparación
        Bank bank = createTestBank();

        // Ejecución
        boolean works = bank.modBalance(10000.0, "4D");

        // Aserciones
        Assertions.assertFalse(works);
    }


    private Bank createTestBank(){
        List<Customer> customers = List.of(
                new Customer("1A", "German", "Garcia", "28041"),
                new Customer("2B", "Alejandro", "Hidalgo", "28042"),
                new Customer("3C", "Fabrizo", "Matute", "28043"),
                new Customer("4D", "Alejandro", "Díaz", "28044")
        );

        Map<String, Account> accountsByIban = Map.of(
                "1A", new Account("1A", "1A", 100000.0),
                "1B", new Account("1B", "1A", 1000000.0),
                "2B", new Account("2B", "2B", 10000.0),
                "3C", new Account("3C", "3C", 10000000.0),
                "4D", new Account("4D", "4D", 1000.0)
        );

        return new Bank("Banco", customers, accountsByIban);
    }
}
