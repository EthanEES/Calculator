package application;

import java.util.function.Consumer;

/**
 * Used by the test suite as a View - it is convenient to have a mock view with public fields.
 */
public class MockView implements ViewInterface {
  public Runnable evaluateMethodToBeNotified = null;
  public Consumer<OpType> setOperatorToBeNotified = null;

@Override
public void addCalculateObserver(Runnable f) {
    evaluateMethodToBeNotified = f;}

@Override
public void addTypeObserver(Consumer<OpType> c) {
    setOperatorToBeNotified = c;
}

@Override
public String getExpression() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getExpression'");
}

@Override
public void setAnswer(String a) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'setAnswer'");
}

@Override
public void startView() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'startView'");
}
}
