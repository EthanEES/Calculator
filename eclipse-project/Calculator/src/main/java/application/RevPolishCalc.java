package application;

import java.util.Scanner;

/**
 * Class that creates an instance of the Reverse Polish Calc and does the nessisary arithemetic.
 *  
 * @author Ethan Eldridge-Smith
 */
public class RevPolishCalc {
  NumStack numStack = new NumStack();

  /**
   * Evaluate function used to perform Reverse Polish arithmetic on the expression passed in.
   * 
   * @param expr A expression of what the user wants to be evaluated.
   * @return Returns a float value that is the calculated result of the expression.
   */
  public float evaluate(String expr) throws InvalidExpression {
    Scanner reader = new Scanner(expr);

    while (reader.hasNext()) {
      if (reader.hasNextInt()) {
        int next = reader.nextInt();
        numStack.push(next);
      } else {
        try {
          float arg2 = numStack.numStack.pop().getValue();
          float arg1 = numStack.numStack.pop().getValue();
          switch (reader.next()) {
            case "+":
              numStack.push(arg1 + arg2);
              break;

            case "-":
              numStack.push(arg1 - arg2);
              break;

            case "*":
              numStack.push(arg1 * arg2);
              break;

            case "/":
              numStack.push(arg1 / arg2);
              break;

            default:
              break;
          }
        } catch (BadTypeException | EmptyStackException e) {
          System.out.println("ssr");
          break;
        }

      }
    }

    float result = 0;
    try {
      result = numStack.numStack.pop().getValue();
    } catch (BadTypeException | EmptyStackException e) {
      System.out.println("Error");
    }

    reader.close();
    return result;
  }

}
