package application;

/**
 * The controller that sits between the calculator model that does actual evaluation and the view
 * that is the part the user interfaces with.
 *  
 * @author Ethan Eldridge-Smith 
 *
 */
public class CalcController {
  private CalcModel model;
  private ViewInterface view;
  private Boolean isInFix = false;


  /**
   * Constructs the calculator using model "m" and an interface "v".
   * 
   * @param m The CalcModel the calculator will be following.
   * @param v The View interface the Calculator will receive the expression from.
   */
  public CalcController(CalcModel m, ViewInterface v) {
    model = m;
    view = v;
    view.addCalculateObserver(() -> {
      try {
        calculate();
      } catch (InvalidExpression e) {
        System.out.println("Error");
      }
    });

    view.addTypeObserver(this::expressionTypeChange);
  }


  /**
   * A method used as an imput to the addTypeObserver, checks 
   * which type the calc is changed too and updates the infix variable.
   * 
   * 
   * @param e An OpType, Standard or RevPolish to change depending on the button pressed.
   */
  public void expressionTypeChange(OpType e) {
    if (e == OpType.STANDARD) {
      this.isInFix = true;
    } else {
      this.isInFix = false;
    }
  }

  /**
   * Calculate function used to initiate the calculation of the expression.
   * @throws InvalidExpression if the expression is invalid and not a string.
   */
  public void calculate() throws InvalidExpression {
    view.setAnswer(Float.toString(model.evaluate(view.getExpression(), isInFix)));
  }


  /**
   * A getter function to return the value of isInFix.
   * 
   * @return Returns the value of isInFix.
   */
  public Boolean getisInFix() {
    return this.isInFix;
  }

}
