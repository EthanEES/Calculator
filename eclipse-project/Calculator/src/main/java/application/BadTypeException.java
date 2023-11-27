package application;


/**
 * A type of exception thrown when the data type of an entry is INVALID
 * 
 * @author Ethan Eldridge-Smith
 * 
 */
public class BadTypeException extends Exception {
  private static final long serialVersionUID = 1L;


  /**
   * Constructs the exception taking in a string message to be printed when the exception is thrown.
   * 
   * @param ErrorMessage A string message to be printed when the exception is thrown.
   */
  public BadTypeException(String ErrorMessage) {
    super(ErrorMessage); 
  }
}
