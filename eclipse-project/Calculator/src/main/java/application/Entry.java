package application;

import java.util.Objects;


/**
 * The entry class is a data type that will contain data of each entry in the calculator.
 * 
 * @author Ethan Eldridge-Smith
 * 
 */
public class Entry {
  private float number;
  private Symbol other;
  private String str;
  private Type type;

  /**
   * Constructs an entry of NUMBER type containing data of a float.
   * 
   * @param value A float to be used in an arithmetic operation.
   */
  public Entry(float value) {
    number = value;
    type = Type.NUMBER;
  }

  /**
   * Constructs an entry of SYMBOL type containing data of a operator to be used.
   * 
   * @param which The symbol to be used in the arithmetic operation.
   */
  public Entry(Symbol which) {
    other = which;
    type = Type.SYMBOL;
  }

  /**
   * Constructs an entry of STRING type containing data of a string to be used.
   * 
   * @param s The string to be used in the arithmetic operation.
   */
  public Entry(String s) {
    str = s;
    type = Type.STRING;
  }

  /**
   * Constructs an entry with no data.
   */
  public Entry() {
    type = Type.INVALID;
  }

  /**
   * Used to fetch the type of data that is in the entry.
   * 
   * @return Returns the type of data stored in the entry.
   */
  public Type getType() {
    return type;
  }

  /**
   * Used to fetch the string data in the entry.
   * 
   * @return Returns the string data in the entry.
   * @throws BadTypeException if the data type is invalid.
   */
  public String getStr() throws BadTypeException {

    if (this.getType() == Type.INVALID) {
      throw new BadTypeException("The type is invalid");
    }

    return str;
  }

  /**
   * Used to fetch the symbol type of the entry.
   * 
   * @return Returns the operator symbol in the entry.
   * @throws BadTypeException if the data type is invalid.
   */
  public Symbol getSymbol() throws BadTypeException {

    if (this.getType() == Type.INVALID) {
      throw new BadTypeException("The type is invalid");
    }

    return other;
  }

  /**
   * Used to fetch the value that is stored in the entry.
   * 
   * @return Returns a float value that is in the entry.
   * @throws BadTypeException if the data type is invalid.
   */
  public float getValue() throws BadTypeException {

    if (this.getType() == Type.INVALID) {
      throw new BadTypeException("The type is invalid");
    }

    return number;
  }

  /**
   * Overrides the hashcode method to creates a hashed value for the current entry.
   * 
   * @return Returns the hashcode value of the entry.
   */
  @Override
  public int hashCode() {
    return Objects.hash(str, type);
  }


  /**
   * Overrides the equals function of the entry class to check if this instance is equal to another
   * object.
   * 
   * @param obj Takes in different object to compare with the original object.
   * @return Returns a boolean value as to if the two objects are equal.
   */
  @Override
  public boolean equals(Object obj) {
    if (this == obj) // checks if the current object is equal to the passed object.
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass()) // checks if the 2 objects are not from the same class, if not
                                      // then they cannot be equal.
      return false;
    Entry other = (Entry) obj;
    return Objects.equals(str, other.str) && type == other.type;
  }

  /**
   * Overrides the toString function to produce a string value of the data stored in the entry.
   * 
   * @return Returns the data within the entry as a string value.
   */
  @Override
  public String toString() {

    try {
      switch (this.getType()) {
        case STRING:
          return this.getStr();

        case NUMBER:
          return Float.toString(this.getValue());

        case SYMBOL:
          return this.getSymbol().toString();

        default:
          throw new BadTypeException("BadTypeExeception");
      }
    } catch (BadTypeException e) {

      return e.getMessage();
    }


  }



}
