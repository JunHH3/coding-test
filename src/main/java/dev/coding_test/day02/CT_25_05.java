package dev.coding_test.day02;

public class CT_25_05 {
    public int solution(int[] fish, int[] prices) {

        int min = 0;
        for (int i = 0; i < prices.length; i++) {
            int sum = fish[i] * prices[i];
            if (prices[i] >= 500) {
                if (min == 0 || min > sum) {
                    min = sum;
                }
            }
        }
        return min;
    }
}