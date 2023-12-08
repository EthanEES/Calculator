package application;

/**
 * Evaluates an expression - the evaluation can be Standard (infix) or reverse polish.
 */
public class CalcModel implements Calculator {
  Calculator revPolish;
  Calculator standard;

  @Override
  public float evaluate(String expression, Boolean infix) throws InvalidExpression {
    return 0.0f;
  }
}
