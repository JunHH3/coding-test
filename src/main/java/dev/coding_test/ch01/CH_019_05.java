package dev.coding_test.ch01;

public class CH_019_05 {
    public int solution(int[] quantities, int[] prices) {

        int min = 0;
        for (int i = 0; i < quantities.length; i++) {
            int sum = quantities[i] * prices[i];

            if (quantities[i] >= 10) {
                if (min > sum || min == 0) {
                    min = sum;
                }
            }
        }
        return min;
    }
}