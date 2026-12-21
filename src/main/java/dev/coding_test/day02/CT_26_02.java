package dev.coding_test.day02;

public class CT_26_02 {
    public int solution(int[] liters, int[] prices) {

        int sum = 0;
        for (int i = 0; i < prices.length; i++) {
            if (1600 <= prices[i]) {
                sum += liters[i] * prices[i];
            }
        }
        return sum;
    }
}