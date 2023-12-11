package application;

/**
 * The controller that sits between the calculator model that does actual evaluation and the view
 * that is the part the user interfaces with.
 */
public class CalcController {
  private CalcModel Model;
  private ViewInterface View;
  private Boolean isInFix = false;

  public CalcController(CalcModel model, ViewInterface view) {
    Model = model;
    View = view;
    View.addCalculateObserver(() -> {
      try {
        calculate();
      } catch (InvalidExpression e) {
        System.out.println("Error");
      }
    });

    View.addTypeObserver(this::expressionTypeChange);
  }

  public void expressionTypeChange(OpType e) {
    if(e == OpType.STANDARD){
      this.isInFix = true; 
    }
    else{
      this.isInFix = false;
    }
  }

  public void calculate() throws InvalidExpression{
    View.setAnswer(Float.toString(Model.evaluate(View.getExpression(), isInFix)));
  }
  
  
  public Boolean getisInFix() {
    return this.isInFix;
  }

}
