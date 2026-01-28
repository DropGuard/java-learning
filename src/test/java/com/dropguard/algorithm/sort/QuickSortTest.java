package com.dropguard.algorithm.sort;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Named.named;

class QuickSortTest {
    private final QuickSort sorter = new QuickSort();

    // 数据工厂：专门负责生产各种奇怪的数组
    static Stream<Arguments> DataFactory() {
        final Random random = new Random();
//        int length = 5000_000;
        int length = 2;
        int bound = 50_000;

        return Stream.of(
                // 使用 Named.of (或者静态导入的 named) 来包裹数据
                Arguments.of(named("常规随机数据", random.ints().limit(length).toArray())),

                Arguments.of(named("高重复率数据 (0-10)", random.ints(length, 0, 10).toArray())),

                Arguments.of(named("正序数组 (Best Case)", IntStream.range(0, bound).toArray())),

                Arguments.of(named("逆序数组 (Worst Case)", IntStream.range(0, bound).map(i -> bound - 1 - i).toArray())),

                Arguments.of(named("空数组 (Edge Case)", new int[]{})),

                Arguments.of(named("单元素数组 (Edge Case)", new int[]{4, 2})),

                Arguments.of(named("全等数组 (Widow Maker)", IntStream.generate(() -> 5).limit(1000).toArray()))
        );
    }

    // 唯一的测试逻辑模板
    // 最好替换调函数递归终止条件的优化。
    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("DataFactory")
    void testSort(int[] input) {
        // 1. 准备预期结果 (Oracle)
        int[] expected = input.clone();
        Arrays.sort(expected);

        // 2. 执行你的排序
        sorter.sort(input);

        // 3. 验证
        assertArrayEquals(expected, input, "排序结果不正确");
    }
}