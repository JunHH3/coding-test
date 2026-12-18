package dev.coding_test.day02;

public class CT_25_07 {
    public int solution(int[] fish, int[] prices) {

        int total = 0;
        for (int i = 0; i < prices.length; i++) {
            int sum = fish[i] * prices[i];
            if (sum >= 3000) {
                sum += 500;
            } else if (sum >= 1000) {
                sum += 200;
            }
            total += sum;
        }
        return total;
    }
}