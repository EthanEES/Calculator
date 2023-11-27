package application;

import java.util.ArrayList;

/**
 * This class is a Stack that will hold a variety of entries for the calculator.
 * 
 * @author Ethan Eldridge-Smith
 * 
 * 
 */
public class Stack {

  private int size = 0; // Variable to keep track of the size of the array during operations.
  private ArrayList<Entry> list = new ArrayList<Entry>(); // ArrayList used as the stack to hold the
                                                          // entrys the user inputs.

  /**
   * The size method fetches the size of the current stack.
   * 
   * @return Returns the size of the stack as an integer.
   */
  public int size() {
    return this.size;
  }

  /**
   * The push method is used to add an item to the stack.
   * 
   * @param e An Entry to be added to the stack.
   */
  public void push(Entry e) {
    list.add(e); // Adds a new Entry to the top of the stack.
    this.size += 1;
  }

  /**
   * The top method is used to fetch the top value of the stack.
   * 
   * @return Returns the top value of the stack.
   * @throws EmptyStackException if the stack is empty.
   */
  public Entry top() throws EmptyStackException {

    if (this.size == 0) { // Checks if the size of the stack is 0, and throws an exception if so.
      throw new EmptyStackException("Stack is Empty");
    }

    return list.get(size - 1); // Returns the value at index at the end of the stack.
  }

  /**
   * The pop method removes the top item of the stack and updates its size.
   * 
   * @return Returns the element that is removed from the stack.
   * @throws EmptyStackException if the stack is empty.
   */
  public Entry pop() throws EmptyStackException {
    Entry ElementToGo = this.top(); // Holds the value to be popped from the stack.
    if (this.size == 0) { // Checks if the size of the stack is 0, and throws an exception if so.
      throw new EmptyStackException("Stack is Empty");
    }

    this.size -= 1;
    list.remove(size); // Removes the top element off the stack.
    return ElementToGo; // Returns the value that was removed from the stack.
  }

  /**
   * Overrides the tostring function to print the stack in order, last to first.
   * 
   * @return Returns a string containing all the elements of the stack.
   */
  @Override
  public String toString() {
    return "List = " + list;
  }

}
