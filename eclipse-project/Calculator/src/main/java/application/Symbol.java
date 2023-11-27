package application;

/**
 * An enum containing the different operators to be used in the calculator.
 * 
 * @author Ethan Eldridge-Smith
 * 
 * 
 * 
 */
public enum Symbol {
  /**
   * Left Bracket "(" operator for arithmetic operations.
   *
   */
  LEFT_BRACKET("LEFT_BRACKET"),
  /**
   * Right Bracket ")" operator for arithmetic operations.
   *
   */
  RIGHT_BRACKET("RIGHT_BRACKET"),
  /**
   * Times "*" operator for arithmetic operations.
   *
   */
  TIME("TIME"),
  /**
   * Divide "/" operator for arithmetic operations.
   *
   */
  DIVIDE("DIVIDE"),
  /**
   * Plus "+" operator for arithmetic operations.
   *
   */
  PLUS("PLUS"),
  /**
   * Minus "-" operator for arithmetic operations.
   *
   */
  MINUS("MINUS"),
  /**
   * An Invalid Symbol type.
   *
   */
  INVALID("INVALID");

  private String symbolString;

  private Symbol(String str) {
    this.symbolString = str;
  }


  /**
   * Overrides the toString method of the Symbol class to return the string value of the element.
   * 
   * @return Returns the string value of the element.
   */
  @Override
  public String toString() {
    return symbolString;
  }



}
