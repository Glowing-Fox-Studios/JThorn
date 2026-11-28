package com.isthisalis.jthorn.coreutil;

public final class Op {

  private Op() {}
  
  public enum ArithOp {
    Add, Sub,
    Mul, Div
  }


  public enum CompOp {
    Gt, Ge, Lt, Le, Eq, Ne
  }


  public enum LogicOp {
    And, Or
  }


  public enum UnaryOp {
    Not, Neg
  }
}
