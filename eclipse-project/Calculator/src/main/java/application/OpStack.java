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

  public Symbol pop() throws BadTypeException, EmptyStackException {
    return opStack.pop().getSymbol();
  }

  public Symbol top() throws BadTypeException, EmptyStackException {
    return opStack.top().getSymbol();
  }

  public int size() {
    return opStack.size();
  }

}
