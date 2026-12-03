package com.isthisalis.jthorn.exception;

/**
 * InterpreterException
 */
public class InterpreterException extends JThornException {

  public InterpreterException(String msg) {
    super(msg);
  }

  public InterpreterException(String msg, int line, int pos) {
    super(formatMessage(msg, line, pos));
  }
}