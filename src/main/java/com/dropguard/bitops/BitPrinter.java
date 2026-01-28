package com.dropguard.bitops;

public class BitPrinter {
    // 打印整数的32位二进制表示
    public String print32Bits(int num) {
        StringBuilder sb = new StringBuilder(32);
        for (int i = 31; i >= 0; i--) {
            sb.append((num >>> i) & 1);
        }
        return sb.toString();
    }
}
