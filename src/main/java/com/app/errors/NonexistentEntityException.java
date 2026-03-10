package com.app.errors;

public class NonexistentEntityException extends Exception {
  public NonexistentEntityException(String message) {
    super(message);
  }

}
