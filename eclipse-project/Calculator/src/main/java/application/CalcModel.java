package application;

/**
 * Evaluates an expression - the evaluation can be Standard (infix) or reverse polish.
 */
public class CalcModel implements Calculator {
  RevPolishCalc revPolish = new RevPolishCalc();
  StandardCalc standard = new StandardCalc();

  @Override
  public float evaluate(String expression, Boolean infix) throws InvalidExpression {

    if (infix == true){
      return standard.evaluate(expression);
    }
    else{
      return revPolish.evaluate(expression);

    }

  }

  
}
