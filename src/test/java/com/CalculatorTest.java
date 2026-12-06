package com;

public class CalculatorTest {

    public static void main(String[] args) {
        //Позитивные тесты
        assertEquals("2+3*4", 14);
        assertEquals("(2+3)*4", 20);
        assertEquals("10/2-3", 2);
        assertEquals("2*(3+4)-5", 9);
        assertEquals(" 2 + 2 ", 4);
        assertEquals("-2147483648", Integer.MIN_VALUE);

        //Негативные тесты
        assertThrows("10/0");
        assertThrows("2**3");
        assertThrows("10/(3-3)");
        assertThrows("2+");
        assertThrows("*2");
        assertThrows("2+a");
        assertThrows("(2+3");
        assertThrows("2+3)");
        assertThrows("()");
        assertThrows("2(3+4)");
        assertThrows("12 34");
        assertThrows("3.14");
        assertThrows("2147483648");
        assertThrows("-");
        assertThrows("");
        assertThrows("   ");

        // Проверка арифметического переполнения.
        assertThrows("2147483647+1");
        assertThrows("-2147483647-2");
        assertThrows("100000*100000");
        assertThrows("(-2147483647-1)/-1");
        assertThrows("-(-2147483647-1)");

        System.out.println("All tests passed!");
    }


    private static void assertEquals(String expression, int expected) {
        int actual = Calculator.evaluate(expression);

        if (expected != actual) {
            throw new AssertionError(
                    expression + ": expected " + expected
                            + ", but got " + actual
            );
        }
    }

    private static void assertThrows(String expression) {
        try {
            Calculator.evaluate(expression);
        } catch (IllegalArgumentException e) {
            return;
        }

        throw new AssertionError(
                "Expected IllegalArgumentException: " + expression
        );
    }

}
