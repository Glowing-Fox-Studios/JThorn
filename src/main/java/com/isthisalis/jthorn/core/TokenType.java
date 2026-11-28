package com.isthisalis.jthorn.core;

import java.util.HashMap;
import java.util.Map;

public enum TokenType {
    Plus,  // +
    Minus, // -
    Slash, // /
    Star,  // *

    LBrace, // {
    RBrace, // }
    LParen, // (
    RParen, // )

    Comma,  // ,
    Assign, // =
    Bang,   // !

    Gt, // >
    Lt, // <
    Ge, // >=
    Le, // <=
    Eq, // ==
    Ne, // !=

    And, // &&
    Or,  // ||

    Id,
    StrLit,
    NumLit,
    Bool,

    // Keywords
    Fn,
    If,
    Elif,
    Else,
    While,
    Break,
    Continue,
    Return,

    // Functions
    Print,
    Input,
    Num,
    Str,

    Eof;
    
    private static final Map<String, TokenType> keywords = new HashMap<>();

    static {

      keywords.put("fn", Fn);
      keywords.put("if", If);
      keywords.put("elif", Elif);
      keywords.put("else", Else);
      keywords.put("while", While);
      keywords.put("break", Break);
      keywords.put("continue", Continue);
      keywords.put("return", Return);

    }

    public static final TokenType resolveType(String text) {
      return keywords.getOrDefault(text, Id);
    }
}
