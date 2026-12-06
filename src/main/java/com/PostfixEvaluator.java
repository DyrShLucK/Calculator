package com;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class PostfixEvaluator {

    //Вычисляем выражение в обратной польской нотации.
    public int evaluate(List<Token> tokens){
        Deque<Integer> operands = new ArrayDeque<>();
        for(Token token : tokens){
            if(token.type() == TokenType.NUMBER){
                operands.push(Integer.parseInt(token.value()));
            }else {
                applyOperator(token.type(), operands);
            }
        }
        if (operands.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return operands.pop();
    }

    //выполнение самой операции
    private void applyOperator(TokenType type, Deque<Integer> operands){
        if (!type.isOperator()) {
            throw new IllegalArgumentException("Unexpected token: " + type);
        }
        if(type.getOperandCount() > operands.size()){
            throw new IllegalArgumentException("Not enough operands");
        }
        if (type == TokenType.NEGATE){
            operands.push(-operands.pop());
            return;
        }
        int b = operands.pop();
        int a = operands.pop();

        int result = switch (type){
            case ADD -> a + b;
            case SUBTRACT -> a - b;
            case MULTIPLY -> a * b;
            case DIVIDE -> {
                if (b == 0){
                    throw new IllegalArgumentException("Division by zero");
                }
                yield a/b;
            }
            default -> throw new IllegalArgumentException("Unexpected operator: " + type);
        };
        operands.push(result);
    }
}
