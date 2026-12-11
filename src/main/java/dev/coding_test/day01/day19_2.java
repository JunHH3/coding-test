package dev.coding_test.day01;

public class day19_2 {

    public int[] solution(int[] prices) {
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] >= 1000) {
                prices[i] = prices[i] * 2;
            } else if (prices[i] >= 500) {
                prices[i] = prices[i] + 200;
            }
        }
        return prices;
    }
}
