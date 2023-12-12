package application;

/**
 * The Class NumStack holds an initial stack for float entries.
 * 
 * @author Ethan Eldridge-Smith
 */
public class NumStack {
  Stack numStack = new Stack();

  /**
   * Push function creates an entry containing a passed in float then pushes it to a stack.
   *  
   * @param f A float value to be added to stack.
   */
  public void push(float f) {
    Entry e = new Entry(f);
    numStack.push(e);
  }

  public float pop() throws BadTypeException, EmptyStackException {
    return numStack.pop().getValue();
  }

  public float top() throws BadTypeException, EmptyStackException {
    return numStack.top().getValue();
  }

  public int size() {
    return numStack.size();
  }
}
