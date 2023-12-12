package application;

/**
 * The Class NumStack holds an initial stack for String entries.
 * 
 * @author Ethan Eldridge-Smith
 */
public class StrStack {
  Stack strStack = new Stack();
  
  /**
   * Push function creates an entry containing a passed in String then pushes it to a stack.
   *  
   * @param str A String value to be added to stack.
   */
  public void push(String str) {
    Entry e = new Entry(str);
    strStack.push(e);
  }

  public String pop() throws BadTypeException, EmptyStackException {
    return strStack.pop().getStr();
  }

  public String top() throws BadTypeException, EmptyStackException {
    return strStack.top().getStr();
  }

  public int size() {
    return strStack.size();
  }
}
