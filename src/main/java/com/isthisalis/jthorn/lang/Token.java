package com.isthisalis.jthorn.lang;

/**
 * Token
 */
public class Token {

  public TokenType type;

  public String content;
  
  public int len;
  public int pos;
  public int line;
  public int offset;

  public Token(TokenType type, int len, int pos, int line, int offset, String content) {
    this.type = type;
    this.len = len;
    this.pos = pos;
    this.line = line;
    this.offset = offset;
    this.content = content;
  }

  @Override
  public String toString() {
    return "Token[Type = " + type + " length = " + len + " position = " + pos + " line = " + line + " offset = " + offset + " content = " + content + " ]";
  }
}
