package application;

import java.util.function.Consumer;

/**
 * The controller that sits between the calculator model that does actual evaluation and the view
 * that is the part the user interfaces with.
 */
public class CalcController {
  private CalcModel Model;
  private ViewInterface View;
  private Boolean isInFix;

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

    View.addTypeObserver(expressionTypeChange());
  }

  private Consumer<OpType> expressionTypeChange() {
    return null;
  }

  public void calculate() throws InvalidExpression{
    Model.evaluate(View.getExpression(), isInFix);
  }

}
