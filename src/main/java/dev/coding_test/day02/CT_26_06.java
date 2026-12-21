package dev.coding_test.day02;

public class CT_26_06 {
    public int solution(int[] liters, int[] prices) {

        int count = 0;
        for (int i = 0; i < prices.length; i++) {
            int sum = liters[i] * prices[i];

            if (1600 <= prices[i] && 30000 <= sum) {
                    count++;
            }
        }
        return count;
    }
}