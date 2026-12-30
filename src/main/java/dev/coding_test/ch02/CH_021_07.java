package dev.coding_test.ch02;

public class CH_021_07 {

    public int solution(int[] prices) {

        int total = 0;
        for (int i = 0; i < prices.length; i++) {
            int result = calculatePrice(prices[i]);
            total += result;
        }
        return total;
    }

    public int calculatePrice(int price) {

        if (price >= 1000) {
            price += 500;
        } else if (price >= 500) {
            price += 200;
        }
        return price;
    }
}