package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;


import org.junit.jupiter.api.Test;

class FacadeStackTests {

  @Test // Test 1 (Testing the constructor of the NumStack class)
  void testNumStackConstructor() {
    NumStack numStack = new NumStack();
    assertNotNull(numStack);
  }

  @Test // Test 2 (Tests the push function of the NumStack Class)
  void testNumStackPush() throws EmptyStackException{
    NumStack numStack = new NumStack();
    numStack.push(2);
    Entry e = new Entry(2);
    assertEquals(e, numStack.numStack.top());

  }

  @Test // Test 3 (Testing the constructor of the OpStack class)
  void testOpStackConstructor() {
    OpStack opStack = new OpStack();
    assertNotNull(opStack);
  }

  @Test // Test 4 (Tests the push function of the OpStack Class)
  void testOpStackPush() throws EmptyStackException{
    OpStack opStack = new OpStack();
    opStack.push(Symbol.DIVIDE);
    Entry e = new Entry(Symbol.DIVIDE);
    assertEquals(e, opStack.opStack.top());
  }

  @Test // Test 5 (Testing the constructor of the StrStack class)
  void testStrStackConstructor() {
    StrStack strStack = new StrStack();
    assertNotNull(strStack);
  }

  @Test // Test 6 (Tests the push function of the StrStack Class)
  void testStrStackPush() throws EmptyStackException{
    StrStack strStack = new StrStack();
    strStack.push("Test");
    Entry e = new Entry("Test");
    assertEquals(e, strStack.numStack.top());
  }


}
