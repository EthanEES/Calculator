package application;

/**
 * The Class NumStack holds an initial stack for Operator entries.
 * 
 * @author Ethan Eldridge-Smith
 */
public class OpStack {
  Stack opStack = new Stack();

  /**
   * Push function creates an entry containing a passed in Symbol then pushes it to a stack.
   *  
   * @param sym A Symbol value to be added to stack.
   */
  public void push(Symbol sym) {
    Entry e = new Entry(sym);
    opStack.push(e);
  }
}
