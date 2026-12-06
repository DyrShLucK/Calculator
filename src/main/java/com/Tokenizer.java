package com;

import java.util.ArrayList;
import java.util.List;

public class Tokenizer {

    public List<Token> tokenize(String input) {

        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Expression is empty");
        }

        int length = input.length();
        int i = 0;
        List<Token> tokens = new ArrayList<>();
        while (i < length) {
            char ch = input.charAt(i);

            if (Character.isWhitespace(ch)) {
                i++;
                continue;
            }
            if (Character.isDigit(ch)) {
                int end = readNumberEnd(input, i);
                tokens.add(new Token(TokenType.NUMBER, input.substring(i, end)));
                i = end;
            } else {
                tokens.add(readSymbol(ch));
                i++;
            }
        }
        return tokens;
    }

    private int readNumberEnd(String input, int i) {
        while (i < input.length() && Character.isDigit(input.charAt(i))) {
            i++;
        }
        return i;
    }

    private Token readSymbol(char ch) {
        TokenType tokenType = switch (ch) {
            case '+' -> TokenType.ADD;
            case '-' -> TokenType.SUBTRACT;
            case '*' -> TokenType.MULTIPLY;
            case '/' -> TokenType.DIVIDE;
            case '(' -> TokenType.LEFT_PARENTHESIS;
            case ')' -> TokenType.RIGHT_PARENTHESIS;
            default -> throw new IllegalArgumentException("Unexpected symbol: " + ch);
        };
        return new Token(tokenType, Character.toString(ch));
    }
}
