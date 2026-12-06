package com;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;


public class PostfixConverter {

    // Преобразование выражения в обратную польскую нотацию с помощью сортировочной станции Дейкстры.
    public List<Token> convert(List<Token> tokens) {

        boolean expectOperand = true;

        List<Token> output = new ArrayList<>();
        Deque<Token> operators = new ArrayDeque<>();

        for (Token token : tokens) {
            if (token.type() == TokenType.NUMBER) {
                if (!expectOperand) {
                    throw new IllegalArgumentException("Expected operator");
                }
                expectOperand = false;

                output.add(token);
                continue;
            }
            if (token.type() == TokenType.LEFT_PARENTHESIS) {
                if (!expectOperand) {
                    throw new IllegalArgumentException("Expected operator");
                }
                operators.push(token);
                continue;
            }
            if (token.type() == TokenType.RIGHT_PARENTHESIS) {
                if (expectOperand) {
                    throw new IllegalArgumentException("Expected operator");
                }

                processRightParenthesis(operators, output);
                continue;
            }
            //обработка унарного минуса
            if (token.type() == TokenType.SUBTRACT && expectOperand) {
                token = new Token(TokenType.NEGATE, "-");
                operators.push(token);
                continue;
            }
            if (expectOperand) {
                throw new IllegalArgumentException("Expected operator");
            }
            processOperator(token, operators, output);
            expectOperand = true;
        }
        //ловим незаконченные выражения
        if (expectOperand) {
            throw new IllegalArgumentException("Expected operand");
        }

        //собираем и проверяем баланс скобок
        while (!operators.isEmpty()) {
            if (operators.peek().type() == TokenType.LEFT_PARENTHESIS) {
                throw new IllegalArgumentException("Unmatched opening parenthesis");
            }
            output.add(operators.pop());
        }
        return output;
    }

    //обрабатываем приоритет операторов
    private void processOperator(Token token, Deque<Token> operators, List<Token> output) {
        while (!operators.isEmpty()) {
            TokenType top = operators.peek().type();
            if (token.type().getPriority() > top.getPriority() || !top.isOperator()) {
                break;
            }
            output.add(operators.pop());

        }
        operators.push(token);

    }

    //обрабатываем выражение в скобках
    private void processRightParenthesis(
            Deque<Token> operators, List<Token> output) {

        while (!operators.isEmpty() && operators.peek().type() != TokenType.LEFT_PARENTHESIS) {
            output.add(operators.pop());
        }
        if (operators.isEmpty()) {
            throw new IllegalArgumentException("Unmatched closing parenthesis");
        }
        operators.pop();
    }
}
