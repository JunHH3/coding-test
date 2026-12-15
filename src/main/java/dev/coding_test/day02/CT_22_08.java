package dev.coding_test.day02;

public class CT_22_08 {
    public int solution(int[] sales) {

        int max = 0;
        int min = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= 300000 && sales[i] > max) {
                max = sales[i];
            }
            if (sales[i] >= 300000 && (min == 0 || sales[i] < min)) {
                min = sales[i];
            }
        }
        return max-min;
    }
}