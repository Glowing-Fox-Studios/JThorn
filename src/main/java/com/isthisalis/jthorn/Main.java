package com.isthisalis.jthorn;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.isthisalis.jthorn.core.Interpreter;
import com.isthisalis.jthorn.core.Lexer;
import com.isthisalis.jthorn.core.Parser;
import com.isthisalis.jthorn.lang.Stmt;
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


          Parser parser = new Parser();
          List<List<Stmt>> parsed = new ArrayList<>();

          for (List<Token> tokens : tokenized) {
            parsed.add(parser.parse(tokens));
          }


          Interpreter interpreter = new Interpreter();
          for (List<Stmt> stmts : parsed) {
            interpreter.interpret(stmts);
          }


        } else System.out.println("No .jth files found!");
    }
}
