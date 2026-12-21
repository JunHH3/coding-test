package dev.coding_test.day02;

public class CT_26_04 {
    public int solution(int[] liters, int[] prices) {

        int min = liters[0] * prices[0];
        for (int i = 0; i < prices.length; i++) {
            int sum = liters[i] * prices[i];

            if (min > sum) {
                min = sum;
            }
        }
        return min;
    }
}