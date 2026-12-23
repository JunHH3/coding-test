package dev.coding_test.ch01;

public class CH_019_04 {
    public int solution(int[] quantities, int[] prices) {

        int min = quantities[0] * prices[0];
        for (int i = 0; i < quantities.length; i++) {
            int sum = quantities[i] * prices[i];

            if (min > sum) {
                min = sum;
            }
        }
        return min;
    }
}