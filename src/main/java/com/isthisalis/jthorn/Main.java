package com.isthisalis.jthorn;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.isthisalis.jthorn.core.Lexer;
import com.isthisalis.jthorn.lang.Token;
import com.isthisalis.jthorn.util.IO;

public class Main {

    public static void main(String[] args) {

        Path[] files = IO.scan("code");

        if (files.length != 0) {
          List<String> codeFiles = new ArrayList<>();
          for (Path path : files) {
            System.out.println(path.toString() + "\n");
            codeFiles.add(IO.load(path));
          }

          Lexer lexer = new Lexer();
          List<List<Token>> tokenized = new ArrayList<>();

          for (String code : codeFiles) {
            tokenized.add(lexer.tokenize(code));
          }

          for (List<Token> tokens : tokenized) {
            for (Token token : tokens) {
              System.out.println(token.toString());
              System.out.println("\n");
            }
          }
        } else System.out.println("No .jth files found!");
    }
}
