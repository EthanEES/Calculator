package application;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ControllerTests {
  CalcModel testModel;
  MockView testView;
  CalcController testController;

  @BeforeEach
  void start(){
    testModel = new CalcModel();
    testView = new MockView();
    testController = new CalcController(testModel, testView);
  }

  @Test // Test 1
  void testCalcConstructor() {
    assertNotNull(testController, "Default Controller construction test");
  }

  @Test // Test 2
  void testCalcModelConstructor() {
    assertNotNull(testModel, "Default Controller construction test");
  }

  @Test // Test 3 test if the expression change function works in the calcController
  void testexpressionChange(){
    testController.expressionTypeChange(OpType.STANDARD);
    assertEquals(testController.getisInFix(), true);
    testController.expressionTypeChange(OpType.REV_POLISH);
    assertEquals(testController.getisInFix(), false);

  }

  @Test // Test 4 - Test if revPolish is run if infix is false
        // Test 5 - Test if standard is run if ifix is true
  void TestCalcModelEvaluate() throws InvalidExpression{
    assertEquals(2, testModel.evaluate("1 1 +", false));
    assertFalse(testModel.evaluate("1 1 +", true) == 2);

  }

}
