package com.dropguard.bitops;

// 数组中有两个数出现了奇数次，其他数出现了偶数次，怎么找到并打印这两个数？
public class SingleNumber {
    public int[] findSingleNumbers(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }

        // 获取 xor 的二进制表示中最右边的 1 的索引
        int rightmostSetBit = xor & -xor;

        int x = 0;
        for (int num : nums) {
            if ((num & rightmostSetBit) != 0) {
                x ^= num;
            }
        }
        return new int[]{x, xor ^ x};
    }
}
