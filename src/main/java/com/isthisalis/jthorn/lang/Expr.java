package com.isthisalis.jthorn.lang;

import java.util.List;

/**
 * Expr
 */
public abstract class Expr {

  public final int line;
  public final int column;

  protected Expr(int line, int column) {
    this.line = line;
    this.column = column;
  }


  public static class Num extends Expr {

    public final double val;

    public Num(double val, int line, int column) {
      super(line, column);
      this.val = val;
    }
  }


  public static class Str extends Expr {

    public final String val;

    public Str(String val, int line, int column) {
      super(line, column);
      this.val = val;
    }
  }


  public static class Id extends Expr {

    public final String name;

    public Id(String name, int line, int column) {
      super(line, column);
      this.name = name;
    }
  }


  public static class Bool extends Expr {

    public final boolean val;

    public Bool(boolean val, int line, int column) {
      super(line, column);
      this.val = val;
    }
  }


  public static class Unary extends Expr {

    public final Op.UnaryOp op;
    public final Expr right;

    public Unary(Op.UnaryOp op, Expr right, int line, int column) {
      super(line, column);
      this.op = op;
      this.right = right;
    }
  }

  public static class Binary extends Expr {
    
    public final Op.Operator op;
    
    public final Expr right;
    public final Expr left;

    public Binary(Expr right, Op.Operator op, Expr left, int line, int column) {
      super(line, column);
      this.op = op;
      this.right = right;
      this.left = left;
    }
  }

  public static class Call extends Expr {
  
    public final Expr callee;

    public final List<Expr> args;

    public Call(Expr callee, List<Expr> args, int line, int column) {
      super(line, column);
      this.callee = callee;
      this.args = args;
    }
  }

  public static class Assign extends Expr {
  
    public final String name;

    public final Expr value;
    
    public Assign(String name, Expr value, int line, int column) {
      super(line, column);
      this.name = name;
      this.value = value;
    }
  }
}
