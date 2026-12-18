package dev.coding_test.day02;

public class CT_25_08 {
    public int solution(int[] fish, int[] prices) {

        int max = 0;
        int min = 0;
        for (int i = 0; i < prices.length; i++) {
            int sum = fish[i] * prices[i];
            if (prices[i] >= 500) {
                if (max < sum) {
                    max = sum;
                }
                if (min == 0 || min > sum) {
                    min = sum;
                }
            }
        }
        return max - min;
    }
}