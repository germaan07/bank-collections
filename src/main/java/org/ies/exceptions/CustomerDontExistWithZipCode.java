package org.ies.exceptions;

public class CustomerDontExistWithZipCode extends Exception {
  private final String zipCode;

  public CustomerDontExistWithZipCode(String zipCode) {
    super("El cliente con residencia en: " + zipCode + " no existe.");
    this.zipCode = zipCode;
  }
}
