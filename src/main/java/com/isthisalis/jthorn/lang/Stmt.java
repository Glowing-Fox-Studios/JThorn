package com.isthisalis.jthorn.lang;

import java.util.List;

public abstract class Stmt {
    
    public static class ExprStmt extends Stmt {

        public final Expr expr;

        public ExprStmt(Expr expr) {
            this.expr = expr;
        }
    }

    public static class Block extends Stmt {

        public final List<Stmt> statements;

        public Block(List<Stmt> statements) {
            this.statements = statements;
        }
        
    }

    public static class If extends Stmt {

        public final Expr condition;

        public final Stmt thenBranch;
        public final Stmt elseBranch;

        public If(Expr condition, Stmt thenBranch, Stmt elseBranch) {
            this.condition = condition;
            this.thenBranch = thenBranch;
            this.elseBranch = elseBranch;
        }
    }

    public static class While extends Stmt {

        public final Expr condition;
        public final Stmt body;
        
        public While(Expr condition, Stmt body) {
            this.condition = condition;
            this.body = body;
        }
    }

    public static class Fn extends Stmt {
    
        public final String name;

        public final List<String> params;

        public final Block body;

        public Fn(String name, List<String> params, Block body) {
            this.name = name;
            this.params = params;
            this.body = body;
        }
    }

    public static class Return extends Stmt {
    
        public final Expr value;

        public Return(Expr value) {
            this.value = value;
        }
    }

    public static class Break extends Stmt {}
    public static class Continue extends Stmt {}
}
