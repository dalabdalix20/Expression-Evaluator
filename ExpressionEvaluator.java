import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * Core Engine for Arithmetic Expression Validation, Conversion, and Evaluation.
 * Uses a Stack factory (Supplier) so the exact same algorithms run on both
 * ArrayStack and LinkedStack without code duplication.
 */
public class ExpressionEvaluator {
    // Instance Variables:
    private final Supplier<Stack<String>> stringStackFactory;
    private final Supplier<Stack<Double>> doubleStackFactory;
    
    //Constructor:
    public ExpressionEvaluator(Supplier<Stack<String>> stringStackFactory,
                               Supplier<Stack<Double>> doubleStackFactory) {
        this.stringStackFactory = stringStackFactory;
        this.doubleStackFactory = doubleStackFactory;
    }

    // 1. TOKENIZER: Splits raw string into numbers, operators, and parentheses
    public List<String> tokenize(String expr) {
        //list of broken characters from the expression
        List<String> tokens = new ArrayList<>();
        int i = 0;//counter
        while (i < expr.length()) {
            char c = expr.charAt(i);
            // if space, skip
            if (Character.isWhitespace(c)) {
                i++;
            } 
            //if number or decimal point, combine
            else if (Character.isDigit(c) || c == '.') {
                StringBuilder num = new StringBuilder();
                while (i < expr.length() && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                    num.append(expr.charAt(i++));
                }
                tokens.add(num.toString());
            } 
            //if one of these "+-*/^()", add and move
            else if ("+-*/^()".indexOf(c) != -1) {
                tokens.add(String.valueOf(c));
                i++;
            } 
            // if any other character was found, throw exception
            else {
                throw new IllegalArgumentException("Invalid character found: " + c);
            }
        }
        return tokens;
    }

    // 2. SYNTAX VALIDATOR: Checks balanced parentheses and valid token order
    public boolean isValid(List<String> tokens) {
        if (tokens == null || tokens.isEmpty()) return false;

        Stack<String> parenStack = stringStackFactory.get();
        boolean expectOperand = true; // Start expecting a number or '('

        for (String token : tokens) {
            if (isNumber(token)) {
                if (!expectOperand) return false; // Two numbers in a row (e.g., "3 4")
                expectOperand = false; // expecting an operator
            } else if (token.equals("(")) {
                if (!expectOperand) return false; // Number before '(' (e.g., "3 (4)")
                parenStack.push(token);
            } else if (token.equals(")")) {
                if (expectOperand || parenStack.isEmpty()) return false; // Empty "()" or unmatched ')'
                parenStack.pop();
                expectOperand = false; // expecting an operator
            } else if (isOperator(token)) {
                if (expectOperand) return false; // Two operators in a row (e.g., "3 + * 4")
                expectOperand = true; // expecting a number or "(" again
            }
        }
        return parenStack.isEmpty() && !expectOperand; // only true if the brackets are closed and there is no hanging operators at the end
    }

    // 3. CORE OPERATION A: Infix-to-Postfix Conversion (Shunting Yard Algorithm)
    public List<String> infixToPostfix(List<String> infixTokens) {
        List<String> output = new ArrayList<>();
        Stack<String> opStack = stringStackFactory.get();

        for (String token : infixTokens) {
            // if number, add to final postfix
            if (isNumber(token)) {
                output.add(token);
            } 
            // if "(" push in stack
            else if (token.equals("(")) {
                opStack.push(token);
            } 
            //if ")" , pop every operator from the stack to the final postfix
            else if (token.equals(")")) {
                while (!opStack.isEmpty() && !opStack.peek().equals("(")) {
                    output.add(opStack.pop());
                }
                if (!opStack.isEmpty()) {
                    opStack.pop(); // Discard "("
                }
            } 
            //if operator, push only if the one before does not have higher or equal precedence
            else if (isOperator(token)) {
                while (!opStack.isEmpty() && isOperator(opStack.peek()) &&
                        hasHigherOrEqualPrecedence(opStack.peek(), token)) {
                    output.add(opStack.pop());// pop higher and equal fisrt
                }
                opStack.push(token);// then add new
            }
        }

        while (!opStack.isEmpty()) {
            output.add(opStack.pop()); // add every operator left in the stack to the final postfix
        }
        return output;
    }

    // 4. CORE OPERATION B: Postfix Evaluation
    public double evaluatePostfix(List<String> postfixTokens) {
        Stack<Double> valStack = doubleStackFactory.get();

        for (String token : postfixTokens) {
            // if number, convert to double and push
            if (isNumber(token)) {
                valStack.push(Double.parseDouble(token));
            } 
            // if operator, pop top two numbers, evaluate and push result back in the stack
            else if (isOperator(token)) {
                double b = valStack.pop();
                double a = valStack.pop();
                valStack.push(applyOperation(a, b, token));
            }
        }
        return valStack.pop();
    }

    // --- Helper Methods ---
    private boolean isNumber(String s) {
        try {
            // try to convert
            Double.parseDouble(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/") || s.equals("^");
    }

    private int precedence(String op) {
        switch (op) {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
                return 2;
            case "^":
                return 3;
            default:
                return 0;
        }
    }

    private boolean hasHigherOrEqualPrecedence(String stackOp, String currentOp) {
        if (currentOp.equals("^")) {
            return precedence(stackOp) > precedence(currentOp); // right-associative
        }
        return precedence(stackOp) >= precedence(currentOp); // left-associative
    }

    private double applyOperation(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                // can not divide by 0
                if (b == 0) throw new ArithmeticException("Division by zero");
                return a / b;
            case "^": return Math.pow(a, b);
            default: throw new IllegalArgumentException("Unknown operator: " + op);
        }
    }
}
