package com.isthisalis.jthorn.exception;

/**
 * LexerException
 */
public class LexerException extends RuntimeException {

  public LexerException(String msg, int line, int pos) {
    super(formatMessage(msg, line, pos));
  }


  private static String formatMessage(String message, int line, int pos) {
    return String.format("%s at line %d : char %d", message, line, pos);
  }
}
