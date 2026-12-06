package com;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class PostfixEvaluator {

    //Вычисляем выражение в обратной польской нотации.
    public int evaluate(List<Token> tokens) {
        Deque<Integer> operands = new ArrayDeque<>();
        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            if (token.type() == TokenType.NUMBER) {
                if (token.value().equals("2147483648") && i + 1 < tokens.size() && tokens.get(i + 1).type() == TokenType.NEGATE) {
                    operands.push(Integer.MIN_VALUE);
                    i++;
                } else {
                    operands.push(Integer.parseInt(token.value()));
                }
            } else {
                try {
                    applyOperator(token.type(), operands);
                } catch (ArithmeticException e) {
                    throw new IllegalArgumentException("Integer overflow", e);
                }
            }
        }
        if (operands.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return operands.pop();
    }

    //выполнение самой операции
    private void applyOperator(TokenType type, Deque<Integer> operands) {
        if (!type.isOperator()) {
            throw new IllegalArgumentException("Unexpected token: " + type);
        }
        if (type.getOperandCount() > operands.size()) {
            throw new IllegalArgumentException("Not enough operands");
        }
        if (type == TokenType.NEGATE) {
            operands.push(Math.negateExact(operands.pop()));
            return;
        }
        int b = operands.pop();
        int a = operands.pop();

        int result = switch (type) {
            case ADD -> Math.addExact(a, b);
            case SUBTRACT -> Math.subtractExact(a, b);
            case MULTIPLY -> Math.multiplyExact(a, b);
            case DIVIDE -> {
                if (b == 0) {
                    throw new IllegalArgumentException("Division by zero");
                }
                // Проверяем переполнение при делении.
                if (a == Integer.MIN_VALUE && b == -1) {
                    throw new ArithmeticException("Integer overflow");
                }

                yield a / b;
            }
            default -> throw new IllegalArgumentException(
                    "Unexpected operator: " + type);
        };
        operands.push(result);
    }
}
