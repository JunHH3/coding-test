package dev.coding_test.ch01;

public class CH_019_06 {
    public int solution(int[] quantities, int[] prices) {

        int count = 0;
        for (int i = 0; i < quantities.length; i++) {
            int sum = quantities[i] * prices[i];

            if (quantities[i] >= 10 && sum >= 5000) {
                count++;
            }
        }
        return count;
    }
}