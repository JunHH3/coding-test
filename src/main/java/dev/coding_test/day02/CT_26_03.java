package dev.coding_test.day02;

public class CT_26_03 {
    public int solution(int[] liters, int[] prices) {

        int max = 0;
        for (int i = 0; i < prices.length; i++) {
            int sum = liters[i] * prices[i];

            if (1600 <= prices[i]) {
                if (max < sum) {
                    max = sum;
                }
            }
        }
        return max;
    }
}