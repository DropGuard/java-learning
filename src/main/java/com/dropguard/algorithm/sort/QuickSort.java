package com.dropguard.algorithm.sort;

import java.util.Random;

class QuickSort implements Sorter {
    private static final int INSERTION_THRESHOLD = 60;
    private final Random random = new Random();

    @Override
    public void sort(int[] nums) {
        if (nums == null || nums.length < 2) return;
        quickSort(nums, 0, nums.length);
    }

    private void quickSort(int[] nums, int l, int r) {
        if (r - l < INSERTION_THRESHOLD) {
            insertionSort(nums, l, r);
            return;
        }
        int pivot = partition(nums, l, r); // 返回左侧闭区间的最后一个元素
        quickSort(nums, l, pivot + 1); // 左半边 <= pivot
        quickSort(nums, pivot + 1, r); // 右半边 > pivot
    }

    private void insertionSort(int[] nums, int l, int r) {
        for (int i = l + 1; i < r; i++) {
            int key = nums[i], j = i;
            while (j > l && nums[j - 1] > key) {
                nums[j] = nums[j - 1];
                j--;
            }
            nums[j] = key;
        }
    }

    private int partition(int[] nums, int l, int r) {
        int pivot = l + random.nextInt(r - l);
        int pivotVal = nums[pivot];
        int i = l, j = r - 1;
        while (true) {
            while (nums[i] < pivotVal) i++;
            while (nums[j] > pivotVal) j--;
            if (i >= j) {
                break;
            }
            swap(nums, i, j);
            i++;
            j--;
        }
        return j;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}