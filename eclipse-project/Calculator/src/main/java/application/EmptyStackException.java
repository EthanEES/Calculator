package application;


/**
 * A type of exception thrown when the stack if empty.
 * 
 * @author Ethan Eldridge-Smith
 * 
 * 
 */
public class EmptyStackException extends Exception {
  private static final long serialVersionUID = 1L;


  /**
   * Constructs the exception taking in a string message to be printed when the exception is thrown.
   * 
   * @param errorMessage A string message to be printed when the exception is thrown.
   */
  public EmptyStackException(String errorMessage) {
    super(errorMessage);
  }
}
