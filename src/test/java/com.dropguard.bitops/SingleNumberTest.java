package com.dropguard.bitops;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.Arrays;
import static com.dropguard.util.TestUtils.parseArray;
import static org.junit.jupiter.api.Assertions.*;

class SingleNumberTest {

    private final SingleNumber singleNumber = new SingleNumber();

    @ParameterizedTest(name = "Case {index}: Input[{0}] => Expected[{1}]")
    @CsvSource(value = {
            // 格式： "输入数组字符串 | 期望结果字符串"
            // 使用 | 作为列分隔符(delimiter)，这样数组内部就可以放心用逗号了
            "1, 2, 1, 3, 2, 5       | 3, 5",
            "-1, 2, -1, -5, 2, 2    | 2, -5",
            "10, 20                 | 10, 20",
            "0, 0, 8, 9             | 8, 9"
    }, delimiter = '|')
    void testFindSingleNumbers(String inputStr, String expectedStr) {
        // 1. Arrange (数据清洗)
        // 将 "1, 2, 3" 这种字符串转回 int[]
        int[] input = parseArray(inputStr);
        int[] expected = parseArray(expectedStr);

        // 2. Act
        int[] result = singleNumber.findSingleNumbers(input);

        // 3. Assert (忽略顺序比较)
        assertMatch(expected, result);
    }


    /**
     * 顺序无关断言
     */
    private void assertMatch(int[] expected, int[] actual) {
        assertNotNull(actual);
        assertEquals(expected.length, actual.length);

        int[] sortedExpected = Arrays.copyOf(expected, expected.length);
        int[] sortedActual = Arrays.copyOf(actual, actual.length);

        Arrays.sort(sortedExpected);
        Arrays.sort(sortedActual);

        assertArrayEquals(sortedExpected, sortedActual,
                () -> "Expected " + Arrays.toString(sortedExpected) + " but got " + Arrays.toString(sortedActual));
    }
}