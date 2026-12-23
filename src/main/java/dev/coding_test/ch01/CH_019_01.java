package dev.coding_test.ch01;

public class CH_019_01 {
    public int solution(int[] quantities, int[] prices) {

        int total = 0;
        for (int i = 0; i < quantities.length; i++) {
            int sum = quantities[i] * prices[i];

            total += sum;
        }
        return total;
    }
}