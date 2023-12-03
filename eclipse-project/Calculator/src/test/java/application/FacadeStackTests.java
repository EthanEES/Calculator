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

  @Test // Test 2
  void testNumStackPush() throws EmptyStackException{
    NumStack numStack = new NumStack();
    numStack.push(2);
    Entry e = new Entry(2);
    assertEquals(e, numStack.numStack.top());

  }

  @Test // Test 3 (Testing the constructor of the Op Stack class)
  void testOpStackConstructor() {
    OpStack opStack = new OpStack();
    assertNotNull(opStack);
  }

  @Test // Test 4
  void testOpStackPush() throws EmptyStackException{
    OpStack opStack = new OpStack();
    opStack.push(Symbol.DIVIDE);
    Entry e = new Entry(Symbol.DIVIDE);
    assertEquals(e, opStack.opStack.top());

  }


}
