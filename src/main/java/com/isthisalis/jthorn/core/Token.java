package com.isthisalis.jthorn.core;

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


  /*public Token(TokenType type, int len, int pos, int line, int offset, boolean bool) {
    this.type = type;
    this.len = len;
    this.pos = pos;
    this.line = line;
    this.offset = offset;
    this.bool = bool;
  }


  public Token(TokenType type, int len, int pos, int line, int offset, int num) {
    this.type = type;
    this.len = len;
    this.pos = pos;
    this.line = line;
    this.offset = offset;
    this.num = num;
  }


  public Token(TokenType type, int len, int pos, int line, int offset, double doubl) {
    this.type = type;
    this.len = len;
    this.pos = pos;
    this.line = line;
    this.offset = offset;
    this.doubl = doubl;
  }


  public Token(TokenType type, int len, int pos, int line, int offset, float fl) {
    this.type = type;
    this.len = len;
    this.pos = pos;
    this.line = line;
    this.offset = offset;
    this.fl = fl;
  }


  public Token(TokenType type, int len, int pos, int line, int offset) {
    this.type = type;
    this.len = len;
    this.pos = pos;
    this.line = line;
    this.offset = offset; 
  }*/

  @Override
  public String toString() {
    return "Token[Type = " + type + " length = " + len + " position = " + pos + " line = " + line + " offset = " + offset + " content = " + content + " ]";
  }
}
