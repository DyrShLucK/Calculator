package com;

import java.util.List;

public final class Calculator {

    private static final Tokenizer TOKENIZER = new Tokenizer();
    private static final PostfixConverter POSTFIX_CONVERTER = new PostfixConverter();
    private static final PostfixEvaluator POSTFIX_EVALUATOR = new PostfixEvaluator();

    private Calculator() {
    }

    public static int evaluate(String expression) {
        List<Token> tokens = TOKENIZER.tokenize(expression);
        tokens = POSTFIX_CONVERTER.convert(tokens);

        return POSTFIX_EVALUATOR.evaluate(tokens);
    }

}
