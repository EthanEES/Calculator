package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;


import org.junit.jupiter.api.Test;

class StackTests {

  @Test // Test 1 (Testing the constructor of the Entry class for the Number variable and its
        // getter)
        // Test 4 (Testing the constructor of the Entry class for the Symbol variable and its
        // getter)
        // Test 5 (Testing the constructor of the Entry class for the String variable and its
        // getter)
        // Test 8 (Testing Type variable and its getter)
        // Test 10 (Testing if BadTypeException is thrown when getting Str, symbol or value of an
        // INVALID type entry)
  void testEntryConstructors() throws BadTypeException {
    Entry En1 = new Entry(2);
    Entry En2 = new Entry(Symbol.PLUS);
    Entry En3 = new Entry("Tester");
    Entry En4 = new Entry();

    assertEquals(En1.getValue(), 2);
    assertEquals(En2.getSymbol(), Symbol.PLUS);
    assertEquals(En3.getStr(), "Tester");

    assertEquals(En1.getType(), Type.NUMBER);
    assertEquals(En2.getType(), Type.SYMBOL);
    assertEquals(En3.getType(), Type.STRING);
    assertEquals(En4.getType(), Type.INVALID);

    assertThrows(BadTypeException.class, () -> {
      En4.getSymbol();
    });
    assertThrows(BadTypeException.class, () -> {
      En4.getStr();
    });
    assertThrows(BadTypeException.class, () -> {
      En4.getValue();
    });
  }

  @Test // Test 2 (Testing the constructors of a variable of data type "Symbol"),
        // Test 3 (Testing the overwritten toString method of the Symbol Enum)
  void testSymbolEnum() {
    Symbol TestLeftBracket = Symbol.LEFT_BRACKET;
    Symbol TestRightBracket = Symbol.RIGHT_BRACKET;
    Symbol TestTime = Symbol.TIME;
    Symbol TestDivide = Symbol.DIVIDE;
    Symbol TestPlus = Symbol.PLUS;
    Symbol TestMinus = Symbol.MINUS;
    Symbol TestInvalid = Symbol.INVALID;

    assertTrue(TestLeftBracket.toString() == "LEFT_BRACKET");
    assertTrue(TestRightBracket.toString() == "RIGHT_BRACKET");
    assertTrue(TestTime.toString() == "TIME");
    assertTrue(TestDivide.toString() == "DIVIDE");
    assertTrue(TestPlus.toString() == "PLUS");
    assertTrue(TestMinus.toString() == "MINUS");
    assertTrue(TestInvalid.toString() == "INVALID");

  }

  @Test // Test 6 (Testing the constructors of a variable of data type "Type")
        // Test 7 (Testing the overwritten toString method of the Type Enum)
  void testTypeEnum() {
    Type TestString = Type.STRING;
    Type TestNumber = Type.NUMBER;
    Type TestSymbol = Type.SYMBOL;
    Type TestInvalid = Type.INVALID;

    assertTrue(TestString.toString() == "STRING");
    assertTrue(TestNumber.toString() == "NUMBER");
    assertTrue(TestSymbol.toString() == "SYMBOL");
    assertTrue(TestInvalid.toString() == "INVALID");

  }

  @Test // Test 9 (Testing the construction of a BadTypeException and its inheritance)
  void testBadTypeExeceptionClass() {
    BadTypeException testException = new BadTypeException("Invalid Type");

    assertEquals(testException.getMessage(), "Invalid Type");
  }

  @Test // Test 27 (Testing the construction of a EmptyStackException and its inheritance)
  void testEmptyStackExceptionClass() {
    EmptyStackException testException = new EmptyStackException("Stack is Empty");

    assertEquals(testException.getMessage(), "Stack is Empty");
  }

  @Test // Test 11 (Testing the overwritten Hashcode method in Entry)
  void testEntryHashCode() {
    Entry En1 = new Entry(2);
    Entry En2 = new Entry(2);

    assertEquals(En1.hashCode(), En2.hashCode());
  }

  @Test // Test 12 (Testing the equals function of the entry class)
        // Test 13 (Tests the equals function of Entry to see if types are equal)
  void testEntryEquals() {
    Entry En1 = new Entry("hello");
    Entry En2 = new Entry("hello");
    Entry En3 = new Entry("world");
    String En4 = ("TestType");

    assertTrue(En1.equals(En1));
    assertFalse(En1.equals(En4));

    assertFalse(En1.equals(null));

    assertTrue(En1.equals(En2) && (En1.equals(En3) == false));

  }


  @Test // Test 14 (Testing tostring function of the entry class for strings)
        // Test 15 (Testing tostring function of the entry class for floats)
        // Test 16 (Testing tostring function of the entry class for symbols)
        // Test 17 (Testing tostring function of the entry class for invalid)
  void testEntrytoString() {
    Entry En1 = new Entry("hello");
    assertTrue(En1.toString().equals("hello"));

    Entry En2 = new Entry(2);

    assertTrue(En2.toString().equals("2.0"));

    Entry En3 = new Entry(Symbol.PLUS);
    assertTrue(En3.toString().equals("PLUS"));

    Entry En4 = new Entry();
    assertTrue(En4.toString().equals("BadTypeExeception"));


  }


  @Test // Test 18 (Testing the size method of the stack class)
        // Test 19 (Testing if an entry can be added to the stack)
        // Test 21 (Testing if the tostring method of stack works)

  // Test 22 (Testing if items are added to list with push())
  // Test 23 (Testing if the size is updated when an item is added)

  // Test 24 (Testing the top function of the stack class)

  // Test 25 (Testing the pop function return value of the stack)
  // Test 26 (Testing if the size of the stack was updated after pop())
  // Test 28 (Testing if pop() throws EmptyStackException when stack size is 0)
  // Test 29 (Testing if top() throws EmptyStackException when stack size is 0)


  void testingStackClass() throws EmptyStackException {
    Stack testStack = new Stack();


    Entry En1 = new Entry("Test");
    Entry En2 = new Entry("Test2");
    Entry En3 = new Entry("Test3");

    assertEquals(testStack.size(), 0);
    assertTrue(testStack.toString() != null);

    testStack.push(En1);

    assertEquals(testStack.size(), 1);

    testStack.push(En1);
    testStack.push(En3);
    testStack.push(En2);
    testStack.push(En1);

    assertTrue(testStack.top() == En1);
    assertTrue(testStack.pop() == En1);
    assertTrue(testStack.size() == 4);

    testStack.pop();
    testStack.pop();
    testStack.pop();
    testStack.pop();

    assertThrows(EmptyStackException.class, () -> {
      testStack.pop();
    });

    assertThrows(EmptyStackException.class, () -> {
      testStack.top();
    });

    System.out.println(testStack.toString());

  }

}


