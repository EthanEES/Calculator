package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class RevPolishCalcTest {

  private RevPolishCalc tested = null;

  @BeforeEach
  private void setup() {
    tested = new RevPolishCalc();
  }
  
  @Test // Test 1
  void testConstructor() {
    assertNotNull(tested, "Calculator construction test");
  }
  @Test // Test 2
  void testNumStack() {
    assertNotNull(tested.numStack, "numStack construction test");
  }

  @Test // Test 3 - Testing the inputs get pushed to stack
        // Test 6 - Testing the size of the stack after popping
  void testNumInputs() throws InvalidExpression, EmptyStackException, BadTypeException{
    tested.evaluate("4 5 6");
    assertEquals(2, tested.numStack.numStack.size());
  }
  
  @Test // Test 4 - Testing the input and output of single and double digits
  void testOpInputs() throws InvalidExpression{
    assertEquals(3, tested.evaluate("1 2 +"));
    assertEquals(2, tested.evaluate("7 5 -"));
    assertEquals(5, tested.evaluate("10 2 /"));
    assertEquals(12, tested.evaluate("3 4 *"));
  }

  @Test // Test 5 - Testing exceptions are thrown when needed
  void testExceptions(){
    assertThrows(EmptyStackException.class, () -> {tested.numStack.numStack.pop();});
  }
  

}