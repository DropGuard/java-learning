package com.dropguard.algorithm.sort;

//插入排序，抓扑克牌，将大数往后挪。
class InsertionSort implements Sorter {
    @Override
    public void sort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i;
            for (; j > 0 && arr[j - 1] > key; j--) {
                arr[j] = arr[j - 1];
            }
            arr[j] = key;
        }
    }
}