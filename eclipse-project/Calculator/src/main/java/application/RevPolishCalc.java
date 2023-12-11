package application;

import java.util.Scanner;

public class RevPolishCalc {
    NumStack numStack = new NumStack();

    public float evaluate(String expr) throws InvalidExpression{
        Scanner reader = new Scanner(expr);

        while(reader.hasNext()){
            if(reader.hasNextInt()){
                int next = reader.nextInt();
                numStack.push(next);
            }
            else{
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
                    // TODO: handle exception
                }
                
            }
        }
        
        float result = 0;
        try {
            result = numStack.numStack.pop().getValue();
        } catch (BadTypeException | EmptyStackException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        reader.close();
        return result;
    }

}
