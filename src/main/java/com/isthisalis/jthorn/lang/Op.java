package com.isthisalis.jthorn.lang;

public final class Op {

  private Op() {}
  
  public enum ArithOp implements Operator {
    Add, Sub,
    Mul, Div
  }


  public enum CompOp implements Operator {
    Gt, Ge, Lt, Le, Eq, Ne
  }


  public enum LogicOp implements Operator {
    And, Or
  }


  public enum UnaryOp implements Operator {
    Not, Neg
  }

  protected interface Operator {}
}
