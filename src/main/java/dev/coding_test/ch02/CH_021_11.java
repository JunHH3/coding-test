package dev.coding_test.ch02;

public class CH_021_11 {

    public int solution(int[] prices, int[] counts) {

        int max = 0;
        int total = 0;
        for (int i = 0; i < prices.length; i++) {
            int result = calculateCost(prices[i], counts[i]);
            if (result >= max) {
                max = result;
            }
            total += result;
        }
        return total - max;
    }

    public int calculateCost(int price, int count) {

        int total = price * count;
        if (total >= 1000) {
            total -= 200;
        } else if (total >= 500) {
            total -= 100;
        }
        return total;
    }
}