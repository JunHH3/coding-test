package dev.coding_test.day01;

public class day18_2 {
    public int[] solution(int[] prices) {
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] >= 1000) {
                prices[i] = prices[i] - 200;
            } else if (500 <= prices[i]){
                prices[i] = prices[i] - 100;
            }
        }
        return prices;
    }
}
