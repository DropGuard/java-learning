package com.dropguard.util;

import java.util.Arrays;

public final class TestUtils {
    private TestUtils() {
    }

    /**
     * 将逗号分隔的字符串解析为整数数组
     * 场景：配合 JUnit 5 的 {@code @CsvSource} 处理数组类型的测试输入。
     *
     * @param str 包含逗号分隔数字的字符串 (例如: "1, 2, 3")。允许为 null。
     * @return 解析后的 int 数组。如果不包含有效数字，返回空数组。
     */
    public static int[] parseArray(String str) {
        if (str == null || str.trim().isEmpty()) return new int[0];
        return Arrays.stream(str.split(","))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();
    }
}
