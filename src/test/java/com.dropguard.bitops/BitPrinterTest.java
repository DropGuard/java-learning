package com.dropguard.bitops;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BitPrinterTest {
    private final BitPrinter printer = new BitPrinter();

    @ParameterizedTest(name = "测试数字: {0}")
    @ValueSource(ints = {
            0,
            1,
            -1,
            4515,
            Integer.MAX_VALUE,
            Integer.MIN_VALUE,
            12345,
            -98765
    })
    @DisplayName("对比自定义实现与 JDK 标准库的结果")
    void testPrint32BitsConsistency(int input) {
        // 1. 获取你的结果
        String myResult = printer.print32Bits(input);

        // 2. 获取 JDK 的结果
        String jdkResult = Integer.toBinaryString(input);

        // 3. 关键架构点：适配层
        // JDK 的 toBinaryString 不会输出前导零（除非是负数），
        // 而你的实现是固定 32 位。我们需要把 JDK 的结果补全为 32 位才能对比。
        String paddedJdkResult = padLeftZeros(jdkResult);

        // 4. 断言：两者必须严格一致
        // 第三个参数是错误提示信息
        assertEquals(paddedJdkResult, myResult,
                "Bit representation mismatch for number: " + input);
    }

    // 辅助方法：给 JDK 的结果补前导零
    private String padLeftZeros(String input) {
        if (input.length() >= 32) {
            return input;
        }
        StringBuilder sb = new StringBuilder();
        while (sb.length() < 32 - input.length()) {
            sb.append('0');
        }
        sb.append(input);
        return sb.toString();
    }
}
