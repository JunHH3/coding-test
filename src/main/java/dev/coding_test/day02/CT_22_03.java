package dev.coding_test.day02;

public class CT_22_03 {
    public int solution(int[] sales) {

        int total = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= 200000) {
                total += sales[i];
            }
        }
        return total;
    }
}