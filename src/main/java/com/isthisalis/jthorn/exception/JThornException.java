package com.isthisalis.jthorn.exception;

public abstract class JThornException extends RuntimeException {

  public JThornException(String msg) {
    super(msg);
  }


  protected static String formatMessage(String message, int line, int pos) {
    return String.format("JThorn: %s at line %d | char %d", message, line, pos);
  }
}
