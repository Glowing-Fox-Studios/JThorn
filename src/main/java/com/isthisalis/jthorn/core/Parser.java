package com.isthisalis.jthorn.core;

import java.util.ArrayList;
import java.util.List;

import com.isthisalis.jthorn.exception.ParseException;

import com.isthisalis.jthorn.lang.Stmt;
import com.isthisalis.jthorn.lang.Expr;
import com.isthisalis.jthorn.lang.Op;
import com.isthisalis.jthorn.lang.Stmt.Block;
import com.isthisalis.jthorn.lang.Stmt.If;
import com.isthisalis.jthorn.lang.Token;
import com.isthisalis.jthorn.lang.TokenType;

public class Parser {
    private List<Token> tokens;
    private int pos = 0;

    public List<Stmt> parse(List<Token> tokens) {
        pos = 0;
        this.tokens = tokens;
        List<Stmt> statements = new ArrayList<>();

        while (!isAtEnd()) {
            statements.add(declaration());
        }

        return statements;
    }

    private Token peek() { return tokens.get(pos); }
    private Token prev() { return tokens.get(pos - 1); }
    private boolean isAtEnd() { return tokens.get(pos).type == TokenType.Eof; }
    private Token advance() { if (!isAtEnd()) { pos++; } return prev(); }
    private boolean check(TokenType type) { return peek().type == type; }

    private boolean match(TokenType... types) {
        for (TokenType type : types) {
            if (check(type)) {
                advance();
                return true;
            }
        }
        return false;
    }

    private Token consume(TokenType type, String errMsg) {
        if (check(type)) {
            return advance();
        } else throw new ParseException(errMsg, peek().line, peek().offset);
    }

    private Stmt declaration() {
        if (match(TokenType.Fn)) {
            return fnStmt();
        } else return statement();
    }

    private Stmt fnStmt() {
        String name = consume(TokenType.Id, "Expected function name after declaration!").content;
        consume(TokenType.LParen, "Expected LParen after function name!");
        List<String> params = new ArrayList<>();

        if (!check(TokenType.RParen)) {
            do {
                params.add(consume(TokenType.Id, "Expected param name!").content);
            } while (match(TokenType.Comma));
        }

        consume(TokenType.RParen, "Expected function params closing!");
        consume(TokenType.LBrace, "Expected function body!");

        return new Stmt.Fn(name, params, block());
    }

    private Stmt statement() {
        if (match(TokenType.If, TokenType.LBrace)) { 
            if (prev().type == TokenType.If) return ifStmt();
            if (prev().type == TokenType.LBrace) return block();
        }

        return exprStatement();
    }

    private Stmt exprStatement() {
        return new Stmt.ExprStmt(expression());
    }

    private Expr expression() {
        return assignment();
    }

    private Expr equality() {
        Expr left = call();

        if(match(TokenType.Eq)) {
            Token opToken = prev();
            return new Expr.Binary(left, Op.CompOp.Eq, call(), opToken.line, opToken.offset);
        } else {
            return left;
        }
    }

    private Block block() {
        List<Stmt> statements = new ArrayList<>();

        while (!check(TokenType.RBrace) && !isAtEnd()) {
            statements.add(declaration());
        }

        consume(TokenType.RBrace, "Expected function body closing!");
        return new Block(statements);
    }

    private Expr primary() {
        if (match(TokenType.NumLit, TokenType.StrLit, TokenType.Id, TokenType.LParen)) {
            if (prev().type == TokenType.NumLit) return new Expr.Num(Double.parseDouble(prev().content), prev().line, prev().offset);
            if (prev().type == TokenType.StrLit) return new Expr.Str(prev().content, prev().line, prev().offset);
            if (prev().type == TokenType.Id) return new Expr.Id(prev().content, prev().line, prev().offset);
            if (prev().type == TokenType.LParen) {
                Expr expr = expression();
                consume(TokenType.RParen, "Expected closing of '(' with ')' !");
                return expr;
            }
        }
        throw new ParseException("Expected expression but received: " + peek().content, peek().line, peek().offset);
    }

    private Stmt ifStmt() {
        Expr condition = expression();

        consume(TokenType.LBrace, "Expected an if block!");
        Stmt thenBranch = block();
        Stmt elseBranch = null;
        if (match(TokenType.Else)) {
            if (match(TokenType.If)) {
                elseBranch = ifStmt();
            } else {
                consume(TokenType.LBrace, "Expected else body!");
                elseBranch = block();
            }
        }
        return new If(condition, thenBranch, elseBranch);
    }

    private Expr call() {
        Expr expr = primary();
        if (match(TokenType.LParen)) {
            List<Expr> args = new ArrayList<>();
            if (!check(TokenType.RParen)) {
                do {
                    args.add(expression());
                } while (match(TokenType.Comma));
            }
            consume(TokenType.RParen, "Expected RParen!");
            return new Expr.Call(expr, args, 0, 0); 
        }
        return expr;
    }

    private Expr assignment() {
        Expr expr = equality();

        while(match(TokenType.Gt, TokenType.Lt, TokenType.Ge, TokenType.Le)) {
            Token op = prev();

            Expr val = assignment();
            if (expr instanceof Expr.Id id) {
                return null;
            }
        }

        if (match(TokenType.Assign)) {
            Token equals = prev();

            Expr val = assignment();
            if (expr instanceof Expr.Id id) {
                return new Expr.Assign(id.name, val, equals.line, equals.offset);
            } else {
                throw new ParseException("Expected variable in equation!", equals.line, equals.offset);
            }
        }

        
        return expr;
    }
}