package com.isthisalis.jthorn.core;

import java.util.ArrayList;
import java.util.List;

import com.isthisalis.jthorn.lang.Environment;
import com.isthisalis.jthorn.lang.Expr;
import com.isthisalis.jthorn.lang.Op;
import com.isthisalis.jthorn.lang.Stmt;

public class Interpreter {
    
    private Environment env = new Environment(null);

    public void interpret(List<Stmt> statements) {
        for (Stmt stmt : statements) {
            execute(stmt);
        }
    }

    private void execute(Stmt statement) {

        if (statement instanceof Stmt.ExprStmt s) evaluate(s.expr);
        if (statement instanceof Stmt.Block b) {
            Environment prev = this.env;
            this.env = new Environment(prev);
            try {
                interpret(b.statements);
            } finally {
                this.env = prev;
            }
        }
        if (statement instanceof Stmt.If i) {
            Object cond = evaluate(i.condition);
            if (isTruthy(cond)) {
                execute(i.thenBranch);
            } else {
                if (i.elseBranch != null) {
                    execute(i.elseBranch);
                }
            }
        }
        if (statement instanceof Stmt.Fn fn) env.define(fn.name, fn);
    }

    private Object evaluate(Expr expr) {

        if (expr instanceof Expr.Num n) return n.val;
        if (expr instanceof Expr.Str str) return str.val;
        if (expr instanceof Expr.Id id) return env.get(id.name);

        if (expr instanceof Expr.Assign a) {
            Object val = evaluate(a.value);
            env.define(a.name, val);
            return val;
        }

        if (expr instanceof Expr.Binary b) {
            Object left = evaluate(b.left);
            Object right = evaluate(b.right);

            if (b.op == Op.CompOp.Eq) { return java.util.Objects.equals(right, left); }
            if (b.op == Op.CompOp.Gt) { return null; }
        }
        
        if (expr instanceof Expr.Call c) {
            if (c.callee instanceof Expr.Id id) {
                List<Object> args = new ArrayList<>();
                    for (Expr e : c.args) {
                        args.add(evaluate(e));
                    }

                if (id.name.equals("print")) {
                    System.out.print(args.size() == 1 ? args.get(0) : args);
                    return null;
                }

                if (id.name.equals("println")) {
                    System.out.print("\n");
                    System.out.println(args.size() == 1 ? args.get(0) : args);
                    return null;
                }
            }

            Object callee = evaluate(c.callee);
            if (callee instanceof Stmt.Fn fn) {
                Environment prev = env;
                env = new Environment(prev);
                for (int x=0; x<fn.params.size(); x++) {
                    env.define(fn.params.get(x), evaluate(c.args.get(x)));
                }
                try {
                    interpret(fn.body.statements);
                } finally {
                    env = prev;
                }
            }
        } 
        return null;
    }

    private final boolean isTruthy(Object obj) {
        if (obj == null) return false;

        if (obj instanceof Boolean b) return b;

        return true;
    }
}
