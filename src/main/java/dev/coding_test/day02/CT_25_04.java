package dev.coding_test.day02;

public class CT_25_04 {
    public int solution(int[] fish, int[] prices) {

        int min = fish[0] * prices[0];
        for (int i = 0; i < prices.length; i++) {
            int sum = fish[i] * prices[i];
            if (min > sum) {
                min = sum;
            }
        }
        return min;
    }
}