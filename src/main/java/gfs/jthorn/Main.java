package gfs.jthorn;

import java.util.List;

import gfs.jthorn.core.Lexer;
import gfs.jthorn.core.Token;

public class Main {

  private static String code;

    public static void main(String[] args) {
      code = """
        fn main() { 
          if x == 10 { 
            print("Hello")
          } 
        }
        """;

        
        Lexer lexer = new Lexer();
        List<Token> tokens = lexer.tokenize(code);

        for (Token token : tokens) {
          System.out.println(token.toString());
          System.out.println("");
        }
    }
}
