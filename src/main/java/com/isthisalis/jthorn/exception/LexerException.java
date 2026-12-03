package com.isthisalis.jthorn.exception;

/**
 * LexerException
 */
public class LexerException extends JThornException {

  public LexerException(String msg, int line, int pos) {
    super(formatMessage(msg, line, pos));
  }
}
