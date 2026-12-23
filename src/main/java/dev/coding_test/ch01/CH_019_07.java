package dev.coding_test.ch01;

public class CH_019_07 {
    public int solution(int[] quantities, int[] prices) {

        int max = 0;
        int min = 0;
        for (int i = 0; i < quantities.length; i++) {
            int sum = quantities[i] * prices[i];

            if (quantities[i] >= 10) {
                if (sum >= 10000) {
                    sum += 2000;
                } else if (sum >= 5000) {
                    sum += 1000;
                }
                if (sum > max) {
                    max = sum;
                }
                if (min > sum || min == 0) {
                    min = sum;
                }
            }
        }
        return max - min;
    }
}