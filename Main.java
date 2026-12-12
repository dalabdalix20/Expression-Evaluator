import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Main Driver Class:
 * Option 1: Interactive Live Demo (for presentation)
 * Option 2: Automated 5-Trial Benchmark (for testing)
 */
public class Main {

    public static void main(String[] args) {
        ExpressionEvaluator arrayEval = new ExpressionEvaluator(ArrayStack::new, ArrayStack::new);
        ExpressionEvaluator linkedEval = new ExpressionEvaluator(LinkedStack::new, LinkedStack::new);

        Scanner scanner = new Scanner(System.in);
        System.out.println("=== CCS 270 Arithmetic Expression Evaluator ===");
        System.out.println("1. Interactive Mode (Live Demo)");
        System.out.println("2. Run Automated Benchmark (5 Trials per Input Size)");
        System.out.print("Select mode (1 or 2): ");

        String choice = scanner.nextLine().trim();
        if (choice.equals("1")) {
            runInteractiveMode(scanner, arrayEval, linkedEval);
        } else {
            runBenchmarkMode(arrayEval, linkedEval);
        }
        scanner.close();
    }

    private static void runInteractiveMode(Scanner scanner,
                                           ExpressionEvaluator arrayEval,
                                           ExpressionEvaluator linkedEval) {
        System.out.println("\nEnter an arithmetic expression (or type 'exit' to quit):");
        while (true) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) break;

            try {
                List<String> tokens = arrayEval.tokenize(input);
                if (!arrayEval.isValid(tokens)) {
                    System.out.println("Syntax Error: Invalid expression format or mismatched parentheses.");
                    continue;
                }

                List<String> postfix = arrayEval.infixToPostfix(tokens);
                double arrayResult = arrayEval.evaluatePostfix(postfix);
                double linkedResult = linkedEval.evaluatePostfix(linkedEval.infixToPostfix(tokens));

                System.out.println("Postfix Notation : " + String.join(" ", postfix));
                System.out.println("ArrayStack Result: " + arrayResult);
                System.out.println("LinkedStack Result: " + linkedResult);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void runBenchmarkMode(ExpressionEvaluator arrayEval,
                                         ExpressionEvaluator linkedEval) {
        // Input sizes measured in number of tokens (n)
        int[] inputSizes = {1000, 5000, 10000, 50000, 100000};
        int trials = 5;

        // JVM Warm-up phase to prevent cold-start skew
        List<String> warmupTokens = generateExpressionTokens(2000);
        for (int i = 0; i < 20; i++) {
            linkedEval.evaluatePostfix(arrayEval.infixToPostfix(warmupTokens));
        }

        System.out.println("\n--- OPERATION 1: INFIX-TO-POSTFIX CONVERSION (nanoseconds) ---");
        System.out.printf("%-14s %-10s %-14s %-14s %-14s %-14s %-14s %-14s%n",
        "Method", "Size(n)", "Trial1", "Trial2", "Trial3", "Trial4", "Trial5", "Mean(ns)");
        for (int n : inputSizes) {
            List<String> tokens = generateExpressionTokens(n);
            runConversionTrials("ArrayStack", arrayEval, tokens, trials);
            runConversionTrials("LinkedStack", linkedEval, tokens, trials);
        }

        System.out.println("\n--- OPERATION 2: POSTFIX EVALUATION (nanoseconds) ---");
        System.out.printf("%-14s %-10s %-14s %-14s %-14s %-14s %-14s %-14s%n",
        "Method", "Size(n)", "Trial1", "Trial2", "Trial3", "Trial4", "Trial5", "Mean(ns)");
        for (int n : inputSizes) {
            List<String> infixTokens = generateExpressionTokens(n);
            List<String> postfixTokens = arrayEval.infixToPostfix(infixTokens);
            runEvaluationTrials("ArrayStack", arrayEval, postfixTokens, trials);
            runEvaluationTrials("LinkedStack", linkedEval, postfixTokens, trials);
        }
    }

    private static void runConversionTrials(String label, ExpressionEvaluator eval,
                                            List<String> tokens, int trials) {
        long sum = 0;
        System.out.printf("%-14s %-10d ", label, tokens.size());
        for (int t = 0; t < trials; t++) {
            System.gc();// clean memory
            long start = System.nanoTime();
            eval.infixToPostfix(tokens);
            long elapsed = System.nanoTime() - start;
            sum += elapsed;
            System.out.printf("%-14d ", elapsed);
        }
        System.out.printf("%-14d%n", (sum / trials));
    }

    private static void runEvaluationTrials(String label, ExpressionEvaluator eval,
                                            List<String> postfixTokens, int trials) {
        long sum = 0;
        System.out.printf("%-14s %-10d ", label, postfixTokens.size());
        for (int t = 0; t < trials; t++) {
            System.gc();// clean memory
            long start = System.nanoTime();
            eval.evaluatePostfix(postfixTokens);
            long elapsed = System.nanoTime() - start;
            sum += elapsed;
            System.out.printf("%-14d ", elapsed);
        }
        System.out.printf("%-14d%n", (sum / trials));
    }

    // Generates a valid nested infix expression with approximately 'targetTokens' tokens
    private static List<String> generateExpressionTokens(int targetTokens) {
        List<String> tokens = new ArrayList<>();
        Random rand = new Random(42); // Fixed seed so both implementations face identical inputs
        String[] ops = {"+", "-", "*", "/"};

        int pairs = targetTokens / 4;
        for (int i = 0; i < pairs; i++) {
            tokens.add("(");
        }
        tokens.add(String.valueOf(rand.nextInt(9) + 1));
        for(int i = 0; i<pairs;i++){
            tokens.add(ops[rand.nextInt(ops.length)]);
            tokens.add(String.valueOf(rand.nextInt(9) + 1));
            tokens.add(")");
        }
        return tokens;
    }
}