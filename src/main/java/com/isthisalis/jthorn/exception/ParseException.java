package com.isthisalis.jthorn.exception;

public class ParseException extends JThornException {

public ParseException(String msg, int line, int pos) {
    super(formatMessage(msg, line, pos));
  }
}
