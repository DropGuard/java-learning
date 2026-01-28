package com.dropguard.algorithm.binarysearch;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Random;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PeakVallyFinderTest {
    private final PeakValleyFinder finder = new PeakValleyFinder();

    private static final int MAX_LENGTH = 100;
    private static final int MAX_VALUE = 50;

    static int[] generateNonAdjacentEqualArray() {
        if (MAX_VALUE < 2) {
            throw new IllegalArgumentException("too small maxValue");
        }
        Random random = new Random();
        int length = random.nextInt(MAX_LENGTH) + 1;
        int[] arr = new int[length];
        arr[0] = random.nextInt(MAX_VALUE);
        for (int i = 1; i < length; i++) {
            int nextVal = arr[i - 1];
            while (nextVal == arr[i - 1]) {
                nextVal = random.nextInt(MAX_VALUE);
            }
            arr[i] = nextVal;
        }
        return arr;
    }

    static Stream<Arguments> randomArrayProvider() {
        return Stream.generate(() -> {
            int[] randomArr = generateNonAdjacentEqualArray();
            return Arguments.of(Named.of("Length: " + randomArr.length, randomArr));
        }).limit(20);
    }

    @DisplayName("测试寻找谷底索引")
    @ParameterizedTest(name = "Fuzz Test (Length: {0})") // 0代表给函数传的第一个参数
    @MethodSource("randomArrayProvider")
    void testFindLocalMinIndex(int[] nums) {
        // Act
        int index = finder.findLocalMinIndex(nums);
        // Assert (复用之前的验证逻辑)
        assertIndexIsLocalMin(nums, index);
    }

    private void assertIndexIsLocalMin(int[] nums, int index) {
        if (nums == null || nums.length == 0) {
            org.junit.jupiter.api.Assertions.assertEquals(-1, index);
            return;
        }
        assertTrue(index >= 0 && index < nums.length, "Index out of bounds");
        int val = nums[index];
        if (index > 0) assertTrue(val < nums[index - 1], "Not smaller than left neighbor");
        if (index < nums.length - 1) assertTrue(val < nums[index + 1], "Not smaller than right neighbor");
    }
}
