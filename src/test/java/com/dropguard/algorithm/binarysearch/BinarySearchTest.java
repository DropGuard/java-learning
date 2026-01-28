package com.dropguard.algorithm.binarysearch;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


import java.util.Arrays;
import java.util.Random;

import static com.dropguard.util.TestUtils.parseArray;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BinarySearchTest {
    private final BinarySearch binarySearch = new BinarySearch();

    @ParameterizedTest(name = "数组{0}测试通过")
    @CsvSource(value = {
            "'1, 2, 2, 2, 3', 2, 1, 3",
    })
    @DisplayName("二分查找测试基础测试")
    void testBasicCases(String arrayStr, int target, int expectedFirst, int expectedLast) {
        int[] nums = parseArray(arrayStr);

        assertEquals(expectedFirst, binarySearch.findFirst(nums, target),
                "FindFirst failed for: " + Arrays.toString(nums));
        assertEquals(expectedLast, binarySearch.findLast(nums, target),
                "FindLast failed for: " + Arrays.toString(nums));
    }


    // 2. 暴力随机测试 (Fuzz Testing / Oracle Mode)
    @RepeatedTest(1000)
    @DisplayName("与暴力算法对比验证")
    void testRandomFuzz() {
        Random random = new Random();
        // 生成随机有序数组
        int[] nums = random.ints(100, 0, 10).sorted().toArray();
        // 随机选一个 target (可能在数组里，也可能不在)
        int target = random.nextInt(15);

        // Oracle: 获取标准答案
        int oracleFirst = linearFindFirst(nums, target);
        int oracleLast = linearFindLast(nums, target);

        // Assert: 你的算法必须和 Oracle 一致
        assertEquals(oracleFirst, binarySearch.findFirst(nums, target),
                () -> "First index mismatch! Array: " + Arrays.toString(nums) + " Target: " + target);
        assertEquals(oracleLast, binarySearch.findLast(nums, target),
                () -> "Last index mismatch! Array: " + Arrays.toString(nums) + " Target: " + target);
    }

    private int linearFindFirst(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) return i;
        }
        return -1;
    }

    private int linearFindLast(int[] nums, int target) {
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] == target) return i;
        }
        return -1;
    }
}
