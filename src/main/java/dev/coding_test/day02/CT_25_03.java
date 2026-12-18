package dev.coding_test.day02;

public class CT_25_03 {
    public int solution(int[] fish, int[] prices) {

        int max = 0;
        for (int i = 0; i < prices.length; i++) {
            int count = fish[i] * prices[i];

            if (prices[i] >= 500) {
                if (count > max) {
                    max = count;
                }
            }
        }
        return max;
    }
}