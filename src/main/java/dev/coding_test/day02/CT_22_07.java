package dev.coding_test.day02;

public class CT_22_07 {
    public int[] solution(int[] prices) {

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] >= 10000) {
                prices[i] += 1000;
            } else if (prices[i] >= 5000) {
                prices[i] += 500;
            }
        }
        return prices;
    }
}