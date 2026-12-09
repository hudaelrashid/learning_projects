package sd.alena.alenapos.utils;

import android.util.Log;

public class Calculator {

    private int pos;
    private String input;

    public double evaluate(String expression) {
        if (expression == null || expression.isEmpty()) return 0;

        // Keep only digits, operators, dot
        expression = expression.replaceAll("[^0-9.+\\-*/]", "");

        this.input = expression;
        this.pos = 0;

        try {
            double result = parseExpression();
            // Skip remaining characters safely
            while (pos < input.length() && (input.charAt(pos) == ' ')) pos++;
            return result;
        } catch (Exception e) {
            Log.e("CalculatorDebug", "Invalid expression: [" + expression + "]", e);
            return 0;
        }
    }

    private void nextChar() {
        pos++;
    }

    private char ch() {
        return pos < input.length() ? input.charAt(pos) : '\0';
    }

    private boolean eat(char charToEat) {
        while (ch() == ' ') nextChar();
        if (ch() == charToEat) {
            nextChar();
            return true;
        }
        return false;
    }

    private double parseExpression() {
        double x = parseTerm();
        while (true) {
            if (eat('+')) x += parseTerm();
            else if (eat('-')) x -= parseTerm();
            else return x;
        }
    }

    private double parseTerm() {
        double x = parseFactor();
        while (true) {
            if (eat('*')) x *= parseFactor();
            else if (eat('/')) {
                double d = parseFactor();
                if (d == 0) throw new ArithmeticException("Divide by zero");
                x /= d;
            }
            else return x;
        }
    }

    private double parseFactor() {
        if (eat('+')) return parseFactor();
        if (eat('-')) return -parseFactor();

        double x;
        int startPos = pos;

        if ((ch() >= '0' && ch() <= '9') || ch() == '.') {
            while ((ch() >= '0' && ch() <= '9') || ch() == '.') nextChar();
            try {
                x = Double.parseDouble(input.substring(startPos, pos));
            } catch (NumberFormatException e) {
                x = 0;
            }
        } else {
            // Unexpected char: skip it instead of crashing
            nextChar();
            x = 0;
        }

        return x;
    }
}
