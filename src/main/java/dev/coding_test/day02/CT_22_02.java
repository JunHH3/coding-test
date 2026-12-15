package dev.coding_test.day02;

public class CT_22_02 {
    public int solution(int[] sales) {

        int min = sales[0];
        for (int i = 0; i < sales.length; i++) {
            if (min > sales[i]) {
                min = sales[i];
            }
        }
        return min;
    }
}