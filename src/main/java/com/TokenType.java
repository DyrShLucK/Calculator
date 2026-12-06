package com;

public enum TokenType {

    NUMBER(0, 0),
    ADD(1, 2),
    SUBTRACT(1, 2),
    MULTIPLY(2, 2),
    DIVIDE(2, 2),
    NEGATE(3, 1),
    LEFT_PARENTHESIS(0, 0),
    RIGHT_PARENTHESIS(0, 0);

    private final int priority;
    private final int operandCount;

    TokenType(int priority, int operandCount) {
        this.priority = priority;
        this.operandCount = operandCount;
    }

    public int getPriority() {
        return priority;
    }

    public int getOperandCount() {
        return operandCount;
    }

    public boolean isOperator() {
        return operandCount > 0;
    }
}
