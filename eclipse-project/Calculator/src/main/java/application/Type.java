package application;


/**
 * An enum containing the different data types that can be used in the calculator.
 * 
 * @author Ethan Eldridge-Smith
 * 
 * 
 * 
 */
public enum Type {
  /**
   * Element to show a String data type.
   *
   */
  STRING("STRING"),
  /**
   * Element to show a Number data type.
   *
   */
  NUMBER("NUMBER"),
  /**
   * Element to show a Symbol data type.
   *
   */
  SYMBOL("SYMBOL"),
  /**
   * Element to show an Invalid data type.
   *
   */
  INVALID("INVALID");

  private String typeString;

  private Type(String str) {
    this.typeString = str;
  }


  /**
   * Overrides the toString method of the Type class to return the string value of the element.
   * 
   * @return Returns the string value of the element.
   */
  @Override
  public String toString() {
    return typeString;
  }



}
