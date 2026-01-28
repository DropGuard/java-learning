package com.dropguard.algorithm.sort;

import java.util.Random;

/**
 * Single-threaded QuickSort implementation using Dual-Way Partitioning.
 * <p>
 * Design choices:
 * 1. Left-closed, Right-open intervals for standard compliance.
 * 2. Randomized Pivot placed at Head (l) to guarantee partition invariant.
 * 3. Dual-Way scanning to handle duplicate elements efficiently (avoiding O(N^2) on all-equal arrays).
 */
class QuickSort implements Sorter {

    private static final int INSERTION_THRESHOLD = 47;
    private final Random random = new Random();

    @Override
    public void sort(int[] nums) {
        if (nums == null || nums.length < 2) return;
        quickSort(nums, 0, nums.length);
    }

    private void quickSort(int[] nums, int l, int r) {
        if (r - l <= INSERTION_THRESHOLD) {
            insertionSort(nums, l, r);
            return;
        }
        // last index in the left half
        int j = partition(nums, l, r);

        quickSort(nums, l, j);
        quickSort(nums, j + 1, r);
    }

    private int partition(int[] nums, int l, int r) {
        // Random Selection: Avoid worst-case on sorted arrays
        int pivotIdx = l + random.nextInt(r - l);
        // Pivot Value
        int pivot = nums[pivotIdx];
        // Move to Head
        swap(nums, l, pivotIdx);
        // l is the pivot
        int i = l + 1;
        int j = r - 1;
        while (true) {
            while (i <= j && nums[i] < pivot) {
                i++;
            }
            while (i <= j && nums[j] > pivot) {
                j--;
            }
            if (i >= j) {
                break;
            }
            swap(nums, i, j);
            i++;
            j--;
        }
        // j stopped at a value <= pivot.
        swap(nums, l, j);
        return j;
    }

    private void insertionSort(int[] nums, int l, int r) {
        for (int i = l + 1; i < r; i++) {
            int key = nums[i];
            int j = i;
            while (j > l && nums[j - 1] > key) {
                nums[j] = nums[j - 1];
                j--;
            }
            nums[j] = key;
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}