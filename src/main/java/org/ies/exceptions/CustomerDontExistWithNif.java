package org.ies.exceptions;

public class CustomerDontExistWithNif extends Exception {
  private final String nif;


  public CustomerDontExistWithNif(String nif) {
    super("El cliente " + nif + " no existe.");
    this.nif = nif;
  }
}
