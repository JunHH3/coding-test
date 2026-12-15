package dev.coding_test.day02;

public class CT_22_05 {
    public int solution(int[] sales) {

        int max = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= 200000 && sales[i] > max) {
                max = sales[i];
            }
        }
        return max;
    }
}