package dev.coding_test.day02;

public class CT_21_8 {
    public int solution(int[] prices, int[] quantities) {

        int total = 0;
        for (int i = 0; i < prices.length; i++) {
            int amount = prices[i] * quantities[i];
            if (amount >= 100000) {
                total -= 10000;
            } else if (amount >= 50000) {
                total -= 5000;
            }
            total += amount;
        }
        return total;
    }
}