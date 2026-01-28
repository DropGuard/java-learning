package com.dropguard.algorithm.binarysearch;


/**
 * 一个无序数组中任意两个相邻位置不相等，
 * 若某一位置比相邻位置要小，那么称为局部最小。
 * 要求返回任意一个局部最小值的索引。
 */
public class PeakValleyFinder {
    public int findLocalMinIndex(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int N = nums.length;
        if (N == 1) {
            return 0;
        }

        if (nums[0] < nums[1]) {
            return 0;
        }
        if (nums[N - 1] < nums[N - 2]) {
            return N - 1;
        }

        int left = 1;
        int right = N - 1;

        while (left < right) {
            int mid = left + ((right - left) >> 1); // 防溢出
            if (nums[mid] > nums[mid - 1]) {
                right = mid;
                continue;
            }
            if (nums[mid] > nums[mid + 1]) {
                left = mid + 1;
                continue;
            }
            return mid;
        }
        return -1;
    }
}