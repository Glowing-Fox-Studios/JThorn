package gfs.jthorn.exception;

/**
 * LexerException
 */
public class LexerException extends RuntimeException {

  public LexerException(String msg, int line, int pos) {
    super(formatMessage(msg, line, pos));
  }


  private static String formatMessage(String message, int line, int pos) {
    return String.format("[Lexer Error!]: at line %d:%s symbol", line, pos, message);
  }
}
