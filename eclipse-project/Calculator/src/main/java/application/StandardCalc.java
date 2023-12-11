package application;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StandardCalc {
    OpStack values = new OpStack();
    RevPolishCalc rpCalc = new RevPolishCalc();

    public float evaluate(String expr) throws InvalidExpression {
        String result = "";
        Map<Symbol, Integer> precedence = new HashMap<>();
        precedence.put(Symbol.LEFT_BRACKET, 0);
        precedence.put(Symbol.RIGHT_BRACKET, 0);
        precedence.put(Symbol.PLUS, 1);
        precedence.put(Symbol.MINUS, 1);
        precedence.put(Symbol.TIME, 2);
        precedence.put(Symbol.DIVIDE, 2);

        Scanner reader = new Scanner(expr);

        while (reader.hasNext()) {
            if (reader.hasNextInt()) {
                int next = reader.nextInt();
                result += " "+ next;
                rpCalc.numStack.push(next);
            } else {
                String opString = reader.next();
                Symbol operator;

                switch (opString) {
                    case "+":
                        operator = Symbol.PLUS;
                        break;
                    case "-":
                        operator = Symbol.MINUS;
                        break;
                    case "(":
                        operator = Symbol.LEFT_BRACKET;
                        break;
                    case ")":
                        operator = Symbol.RIGHT_BRACKET;
                        break;
                    case "*":
                        operator = Symbol.TIME;
                        break;
                    case "/":
                        operator = Symbol.DIVIDE;
                        break;
                    default:
                        operator = Symbol.INVALID;
                        break;
                }

                try {
                    if (values.opStack.size() > 0) {
                        while ((values.opStack.size() > 0) && precedence.get(values.opStack.top().getSymbol()) >= precedence.get(operator)) { // While there is an operator B of higher or equal precidence than A at the top of the stack...
                            result += " " + values.opStack.pop(); //  ...pop B off the stack and append it to the output.
                        }
                    }

                    if (operator == Symbol.LEFT_BRACKET) { // If the token is an opening bracket... 
                        values.opStack.push(new Entry(operator)); // ...then push it onto the stack.
                    } 

                    else if (operator == Symbol.RIGHT_BRACKET) { // if the operator is a right bracket...
                        while (values.opStack.top().getSymbol() != Symbol.LEFT_BRACKET) { //... Pop operators off the stack and append them to the output, until the operator at the top of the stack is a opening bracket.
                            result += " " + values.opStack.pop();
                        }
                        values.opStack.pop(); // Discard the left bracket
                    } 
                    
                    else {
                        values.opStack.push(new Entry(operator)); // IF the token is an operator, not an opening or closing bracket, push A onto stack.
                    }

                } catch (BadTypeException | EmptyStackException e) {
                    e.printStackTrace();
                }
            }
        }

        while (values.opStack.size() > 0) { // While there are still operator tokens in the stack...
            try {
                result += " " + values.opStack.pop(); // ...pop the operator of the stack and append it to the output
            } catch (EmptyStackException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Postfix Expression: " + result);
        reader.close();

        return 0f; // Placeholder return value
    }
}
