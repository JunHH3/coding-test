package dev.coding_test.day02;

public class CT_21_7 {
    public int solution(int[] liters, int[] prices) {
        int total = 0;

        for (int i = 0; i < prices.length; i++) {
            total = total + (liters[i] * prices[i]);
        }
        return total;
    }
}