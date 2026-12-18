package dev.coding_test.day02;

public class CT_25_02 {
    public int solution(int[] fish, int[] prices) {

        int sum = 0;
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] >= 500) {
                sum += fish[i] * prices[i];
            }
        }
        return sum;
    }
}