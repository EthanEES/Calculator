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
      float result = standard.evaluate(expression);
      standard = new StandardCalc();
      return result;
    }
    else{
      float result = revPolish.evaluate(expression);
      revPolish = new RevPolishCalc();
      return result;

    }
    

  }

  
}
