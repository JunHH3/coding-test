package dev.coding_test.day02;

public class CT_22_04 {
    public int solution(int[] sales) {

        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= 300000) {
                count++;
            }
        }
        return count;
    }
}