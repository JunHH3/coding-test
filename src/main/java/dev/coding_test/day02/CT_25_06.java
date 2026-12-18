package dev.coding_test.day02;

public class CT_25_06 {
    public int solution(int[] fish, int[] prices) {

        int count = 0;
        for (int i = 0; i < prices.length; i++) {
            int sum = fish[i] * prices[i];
            if (prices[i] >= 500 && sum >= 2000) {
                count++;
            }
        }
        return count;
    }
}