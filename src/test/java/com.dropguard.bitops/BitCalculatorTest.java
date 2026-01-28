package com.dropguard.bitops;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

public class BitCalculatorTest {
    private final BitCalculator calculator = new BitCalculator();

    static Stream<Arguments> bitwiseDataProvider() {
        return Stream.of(

                arguments(10, 2),
                arguments(10, 3),
                arguments(0, 5),


                arguments(-10, 2),
                arguments(7, -3),
                arguments(-10, -2),


                arguments(Integer.MAX_VALUE, 1),
                arguments(Integer.MAX_VALUE, -1),
                arguments(Integer.MIN_VALUE, 1),
                // MIN_VALUE / -1 在 Java 中不会抛错，但结果仍是 MIN_VALUE (溢出)
                arguments(Integer.MIN_VALUE, -1),

                // 混合边界
                arguments(Integer.MAX_VALUE, Integer.MIN_VALUE),
                arguments(Integer.MIN_VALUE, Integer.MAX_VALUE)
        );
    }

    @ParameterizedTest(name = "Add: {0} + {1}")
    @MethodSource("bitwiseDataProvider")
    void testAdd(int a, int b) {
        assertEquals(a + b, calculator.Add(a, b),
                () -> String.format("Failed for %d + %d", a, b));
    }

    @ParameterizedTest(name = "Sub: {0} + {1}")
    @MethodSource("bitwiseDataProvider")
    void testSub(int a, int b) {
        assertEquals(a - b, calculator.Sub(a, b),
                () -> String.format("Failed for %d + %d", a, b));
    }

    @ParameterizedTest(name = "Mul: {0} + {1}")
    @MethodSource("bitwiseDataProvider")
    void testMul(int a, int b) {
        assertEquals(a * b, calculator.Mul(a, b),
                () -> String.format("Failed for %d + %d", a, b));
    }

    @ParameterizedTest(name = "Div: {0} + {1}")
    @MethodSource("bitwiseDataProvider")
    void testDiv(int a, int b) {
        assertEquals(a / b, calculator.Div(a, b),
                () -> String.format("Failed for %d + %d", a, b));
    }
}
