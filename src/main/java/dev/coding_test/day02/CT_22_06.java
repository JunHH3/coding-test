package dev.coding_test.day02;

public class CT_22_06 {
    public int solution(int[] sales) {

        int min = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= 200000 && (min == 0 || sales[i] < min)){
                min = sales[i];
            }
        }
        return min;
    }
}