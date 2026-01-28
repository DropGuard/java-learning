package com.dropguard.bitops;

// 只用位运算，不能用Long，模拟32位整数的加减乘除
public class BitCalculator {

    public int Add(int a, int b) {
        while (b != 0) {
            int sum = a ^ b;
            b = (a & b) << 1;
            a = sum;
        }
        return a;
    }

    private int negate(int a) {
        return Add(~a, 1);
    }

    public int Sub(int a, int b) {
        return Add(a, negate(b));
    }

    public int Mul(int a, int b) {
        int res = 0;
        while (b != 0) {
            if ((b & 1) != 0) {
                res = Add(res, a);
            }
            b >>>= 1;
            a <<= 1;
        }
        return res;
    }

    public int Div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        // 此结果是Integer.MAX_VALUE + 1，无法用32位整数表示，相当于被取余了
        if (a == Integer.MIN_VALUE && b == -1) {
            return Integer.MIN_VALUE;
        }
        //记录结果正负号
        boolean negative = (a ^ b) < 0;

        // 转换为负数处理
        if (a > 0) a = negate(a);
        if (b > 0) b = negate(b);

        int res = 0;

        // 当被除数的绝对值 >= 除数的绝对值(都是负数,所以 a <= b)
        while (a <= b) {
            int current = b; // current 是 b 的 multiple 倍
            int multiple = 1;

            // current不断翻倍，逼近但不能超过 a， 也不能越界
            while (current >= (Integer.MIN_VALUE >> 1) && a <= (current << 1)) {
                // 保存最后一个满足条件的值
                current <<= 1;
                multiple <<= 1;
            }

            a = Sub(a, current);
            res = Add(res, multiple);
        }
        return negative ? negate(res) : res;
    }
}
