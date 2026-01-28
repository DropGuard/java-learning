package com.dropguard.algorithm.binarysearch;

public class BinarySearch {
    public int findFirst(int[] arr, int target) {
        int left = 0;
        int right = arr.length; // 左闭右开区间 [0, n)
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= target) {
                right = mid; // 即使相等，也向左收缩，为了找最左边的
            } else {
                left = mid + 1;
            }
        }
        if (left < arr.length && arr[left] == target) {
            return left;
        }
        return -1;
    }

    public int findLast(int[] arr, int target) {
        int left = 0;
        int right = arr.length; // 左闭右开区间 [0, n)
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] <= target) {
                left = mid + 1; // 即使相等，也向右收缩（left 越过 mid），为了找最右边的
            } else {
                right = mid;
            }
        }
        // 循环结束后，left 指向“第一个 > target”的位置
        int res = left - 1;
        if (res >= 0 && arr[res] == target) {
            return res;
        }
        return -1;
    }

}
