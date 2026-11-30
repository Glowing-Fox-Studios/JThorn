package com.isthisalis.jthorn.core;

import java.util.ArrayList;
import java.util.List;

import com.isthisalis.jthorn.exception.LexerException;
import com.isthisalis.jthorn.lang.Token;
import com.isthisalis.jthorn.lang.TokenType;

/**
 * Lexer
 */
public class Lexer {

  private char[] source;
  private int pos;
  private int line;
  private int offset;
  private List<Token> tokens;


  public Lexer() {}


  public List<Token> tokenize(String source) throws LexerException {
    this.source = source.toCharArray();
    this.pos = 0;
    this.line = 1;
    this.offset = 0;
    this.tokens = new ArrayList<>();


    while (pos <source.length()) {
      char c = peek(0);

      if (Character.isWhitespace(c)) {
        advance(1);
        continue;
      }

      switch (c) {
        case '+': 
          push(TokenType.Plus, "+");
          advance(1);
          break;

        case '-': 
          push(TokenType.Minus, "-");
          advance(1);
          break;

        case '*':
          push(TokenType.Star, "*");
          advance(1);
          break;

        case '/': 
          push(TokenType.Slash, "/");
          advance(1);
          break;

        case '{': 
          push(TokenType.LBrace, "{");
          advance(1);
          break;

        case '}': 
          push(TokenType.RBrace, "}");
          advance(1);
          break;

        case ',':
          push(TokenType.Comma, ",");
          advance(1);
          break;

        case '(':
          push(TokenType.LParen, "(");
          advance(1);
          break;

        case ')':
          push(TokenType.RParen, ")");
          advance(1);
          break;

        case '=':
          if (peek(1) == '=') { push(TokenType.Eq, "=="); advance(2); break; }
          push(TokenType.Assign, "="); advance(1);
          break;

        case '!':
          if (peek(1) == '=') { push(TokenType.Ne, "!="); advance(2); break; }
          push(TokenType.Bang, "!"); advance(1); break;

        case '>':
          if (peek(1) == '=') { push(TokenType.Ge, ">="); advance(2); break; }
          push(TokenType.Gt, ">"); advance(1); break;

        case '<': 
          if (peek(1) == '=') { push(TokenType.Le, "<="); advance(2); break; }
          push(TokenType.Lt, "<"); advance(1); break;

        case '&':
          if (peek(1) == '&') { push(TokenType.And, "&&"); advance(2); break; }
          throw new LexerException("Expected '&&' but found '&' ", line, pos);

        case '|':
          if (peek(1) == '|') { push(TokenType.Or, "||"); advance(2); break; }
          throw new LexerException("Expected '||' but found '|' ", line, pos);

        case '"':
          tokenizeStr();
          break;

        default:
          if (Character.isDigit(c)) { tokenizeNum(); break; }
          if (Character.isLetter(c) || c == '_') { tokenizeIdent(); break; }
          throw new LexerException("Unexpected symbol: "+c, line, pos);
      }
    }

    tokens.add(new Token(TokenType.Eof, 1, pos, line, offset, ""));
    return tokens;
  }


  private char peek(int offset) {
    int idx = this.pos + offset;
    if (idx >= source.length) {
      return '\0';
    }
    return source[idx];
  }


  private void advance(int steps) {
    for (int i=0; i <steps; i++) {
      if (pos < source.length) {
        if (source[pos] == '\n') {
          line++;
          offset = 0;
        } else offset++;
        pos++;
      }
    }
  }


  private void push(TokenType type, int startLen, int startPos, int startLine, int startOffset, String text) {
    tokens.add(new Token(type, startLen, startPos, startLine, startOffset, text));
  }

  private void push(TokenType type, String text) {
    tokens.add(new Token(type, text.length(), pos, line, offset, text));
  }


  private void tokenizeIdent() {
    int startPos = pos;
    int startLine = line;
    int startOffset = offset;

    while (Character.isLetterOrDigit(peek(0)) || peek(0) == '_') {
      advance(1);
    }

    String text = new String(source, startPos, pos - startPos);
    TokenType type = TokenType.resolveType(text);
    push(type, text.length(), startPos, startLine, startOffset, text);
  }


  private void tokenizeStr() {
    int startPos = pos;
    int startLine = line;
    int startOffset = offset;
    
    advance(1);
    StringBuilder sb = new StringBuilder();

    while (peek(0) != '"' && pos < source.length) {
      if (peek(0) == '\n') throw new LexerException("Found newline in string literal", line, pos);

      sb.append(peek(0));
      advance(1);
    }

    if ( pos >= source.length) throw new LexerException("Unterminated string literal", line, pos);

    advance(1);
    push(TokenType.StrLit, sb.toString().length(), startPos, startLine, startOffset, sb.toString());
    //push(TokenType.StrLit, sb.toString());
  }


  private void tokenizeNum() {
    int startPos = pos;
    int startLine = line;
    int startOffset = offset;
    boolean hasDot = false;

    while (Character.isDigit(peek(0)) || peek(0) == '.') {
      if (peek(0) == '.') {
        if (hasDot) throw new LexerException("Num cannot contain more than 1 decimal point", line, pos);
        hasDot = true;
      }
      advance(1);
    }

    String num = new String(source, startPos, pos - startPos);
    push(TokenType.NumLit, num.length(), startPos, startLine, startOffset, num);
  }

}
