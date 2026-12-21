package dev.coding_test.day02;

public class CT_26_07 {
    public int solution(int[] liters, int[] prices) {

        int total = 0;
        for (int i = 0; i < prices.length; i++) {
            int sum = liters[i] * prices[i];

            if (50000 <= sum) {
                sum -= 5000;
            } else if (30000 <= sum) {
                sum -= 2000;
            }
           total += sum;
        }
        return total;
    }
}